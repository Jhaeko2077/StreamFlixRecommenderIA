package com.senati.streamflix.service;

import com.senati.streamflix.model.Movie;
import com.senati.streamflix.model.Rating;
import com.senati.streamflix.model.User;
import com.senati.streamflix.model.UserProfile;
import com.senati.streamflix.model.WatchHistory;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class UserProfileService {
    private final CatalogDataStore dataStore;

    public UserProfileService(CatalogDataStore dataStore) {
        this.dataStore = dataStore;
    }

    public UserProfile buildProfile(long userId) {
        User user = dataStore.findUser(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + userId));
        List<Rating> userRatings = dataStore.getRatings().stream()
                .filter(rating -> rating.getUserId() == userId)
                .toList();
        List<WatchHistory> userHistory = dataStore.getWatchHistory().stream()
                .filter(history -> history.getUserId() == userId)
                .toList();

        UserProfile profile = new UserProfile();
        profile.setUserId(user.getId());
        profile.setUserName(user.getName());
        profile.setAverageRating(userRatings.stream().mapToDouble(Rating::getValue).average().orElse(3.0));
        profile.setAverageWatchMinutes(userHistory.stream().mapToInt(WatchHistory::getWatchedMinutes).average().orElse(60.0));
        profile.setMonthlyFrequency(userHistory.size());
        profile.setPreferredGenres(weightedFeatureMap(userRatings, Movie::getGenres));
        profile.setPreferredTags(weightedFeatureMap(userRatings, Movie::getTags));
        profile.setPreferredActors(weightedFeatureMap(userRatings, Movie::getActors).keySet().stream().limit(4).toList());
        return profile;
    }

    private Map<String, Double> weightedFeatureMap(List<Rating> ratings, Function<Movie, List<String>> featureExtractor) {
        Map<String, Double> weights = new LinkedHashMap<>();
        for (Rating rating : ratings) {
            dataStore.findMovie(rating.getMovieId()).ifPresent(movie -> {
                for (String feature : featureExtractor.apply(movie)) {
                    weights.merge(feature, rating.getValue(), Double::sum);
                }
            });
        }

        double total = weights.values().stream().mapToDouble(Double::doubleValue).sum();
        if (total == 0.0) {
            return Map.of();
        }

        return weights.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> round(entry.getValue() / total),
                        (left, right) -> left,
                        LinkedHashMap::new
                ));
    }

    private double round(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }
}

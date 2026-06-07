package com.senati.streamflix.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.senati.streamflix.model.Favorite;
import com.senati.streamflix.model.Movie;
import com.senati.streamflix.model.Rating;
import com.senati.streamflix.model.User;
import com.senati.streamflix.model.WatchHistory;
import com.senati.streamflix.model.WatchTime;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CatalogDataStore {
    private final ObjectMapper objectMapper;
    private List<User> users = new ArrayList<>();
    private List<Movie> movies = new ArrayList<>();
    private List<Rating> ratings = new ArrayList<>();
    private List<WatchHistory> watchHistory = new ArrayList<>();
    private List<Favorite> favorites = new ArrayList<>();
    private List<WatchTime> watchTimes = new ArrayList<>();

    public CatalogDataStore(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper.findAndRegisterModules();
    }

    @PostConstruct
    void loadData() throws IOException {
        users = readList("data/users.json", new TypeReference<>() {});
        movies = readList("data/movies.json", new TypeReference<>() {});
        ratings = readList("data/ratings.json", new TypeReference<>() {});
        watchHistory = readList("data/watch_history.json", new TypeReference<>() {});
        favorites = readList("data/favorites.json", new TypeReference<>() {});
        watchTimes = readList("data/watch_time.json", new TypeReference<>() {});
    }

    private <T> List<T> readList(String resourcePath, TypeReference<List<T>> typeReference) throws IOException {
        try (InputStream inputStream = new ClassPathResource(resourcePath).getInputStream()) {
            return objectMapper.readValue(inputStream, typeReference);
        }
    }

    public List<User> getUsers() {
        return users;
    }

    public Optional<User> findUser(long userId) {
        return users.stream().filter(user -> user.getId() == userId).findFirst();
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public Optional<Movie> findMovie(long movieId) {
        return movies.stream().filter(movie -> movie.getId() == movieId).findFirst();
    }

    public List<Rating> getRatings() {
        return ratings;
    }

    public List<WatchHistory> getWatchHistory() {
        return watchHistory;
    }

    public List<Favorite> getFavorites() {
        return favorites;
    }

    public List<WatchTime> getWatchTimes() {
        return watchTimes;
    }

    public Map<Long, Double> ratingsForUser(long userId) {
        return ratings.stream()
                .filter(rating -> rating.getUserId() == userId)
                .collect(Collectors.toMap(Rating::getMovieId, Rating::getValue, (left, right) -> right));
    }

    public Map<Long, Map<Long, Double>> ratingsByUser() {
        Map<Long, Map<Long, Double>> result = new HashMap<>();
        for (Rating rating : ratings) {
            result.computeIfAbsent(rating.getUserId(), ignored -> new HashMap<>())
                    .put(rating.getMovieId(), rating.getValue());
        }
        return result;
    }

    public Set<Long> watchedMovieIds(long userId) {
        return watchHistory.stream()
                .filter(history -> history.getUserId() == userId)
                .map(WatchHistory::getMovieId)
                .collect(Collectors.toSet());
    }

    public Set<Long> favoriteMovieIds(long userId) {
        return favorites.stream()
                .filter(favorite -> favorite.getUserId() == userId)
                .map(Favorite::getMovieId)
                .collect(Collectors.toSet());
    }

    public List<Movie> popularBaselineTop10() {
        return movies.stream()
                .sorted(Comparator.comparingDouble(Movie::getPopularityScore)
                        .thenComparing(Movie::getAverageRating)
                        .reversed())
                .limit(10)
                .toList();
    }
}

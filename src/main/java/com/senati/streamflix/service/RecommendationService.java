package com.senati.streamflix.service;

import com.senati.streamflix.model.DecisionResult;
import com.senati.streamflix.model.Movie;
import com.senati.streamflix.model.Recommendation;
import com.senati.streamflix.model.UserProfile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    private static final double COLLABORATIVE_WEIGHT = 0.45;
    private static final double CONTENT_WEIGHT = 0.30;
    private static final double DECISION_TREE_WEIGHT = 0.15;
    private static final double POPULARITY_WEIGHT = 0.10;

    private final CatalogDataStore dataStore;
    private final UserProfileService userProfileService;
    private final SimilarityService similarityService;
    private final DecisionTreeService decisionTreeService;
    private final CatalogTraversalService catalogTraversalService;

    public RecommendationService(CatalogDataStore dataStore, UserProfileService userProfileService,
                                 SimilarityService similarityService, DecisionTreeService decisionTreeService,
                                 CatalogTraversalService catalogTraversalService) {
        this.dataStore = dataStore;
        this.userProfileService = userProfileService;
        this.similarityService = similarityService;
        this.decisionTreeService = decisionTreeService;
        this.catalogTraversalService = catalogTraversalService;
    }

    public List<Recommendation> recommend(long userId) {
        UserProfile profile = userProfileService.buildProfile(userId);
        Set<Long> alreadyWatched = new LinkedHashSet<>(dataStore.watchedMovieIds(userId));
        alreadyWatched.addAll(dataStore.favoriteMovieIds(userId));
        List<Movie> recursivelyMatched = catalogTraversalService.traverseCatalog(dataStore.getMovies(), profile, 3);
        Set<Long> recursiveIds = recursivelyMatched.stream().map(Movie::getId).collect(Collectors.toSet());
        DecisionResult decisionResult = decisionTreeService.classify(profile);

        List<Recommendation> recommendations = new ArrayList<>();
        for (Movie movie : dataStore.getMovies()) {
            if (alreadyWatched.contains(movie.getId())) {
                continue;
            }

            double collaborative = collaborativeScore(userId, movie);
            double content = contentScore(profile, movie);
            double tree = decisionTreeScore(decisionResult, profile, movie);
            double popularity = popularityRecencyScore(movie);
            if (recursiveIds.contains(movie.getId())) {
                content = Math.min(1.0, content + 0.08);
            }

            double finalScore = COLLABORATIVE_WEIGHT * collaborative
                    + CONTENT_WEIGHT * content
                    + DECISION_TREE_WEIGHT * tree
                    + POPULARITY_WEIGHT * popularity;

            Map<String, Double> components = new LinkedHashMap<>();
            components.put("collaborativeFiltering", round(collaborative));
            components.put("contentBased", round(content));
            components.put("decisionTree", round(tree));
            components.put("popularityRecency", round(popularity));

            recommendations.add(new Recommendation(
                    movie.getId(),
                    movie.getTitle(),
                    movie.getYear(),
                    round(finalScore * 100.0),
                    explanation(profile, movie, decisionResult, components),
                    components
            ));
        }

        return recommendations.stream()
                .sorted(Comparator.comparingDouble(Recommendation::getScore).reversed())
                .limit(10)
                .toList();
    }

    public UserProfile profile(long userId) {
        return userProfileService.buildProfile(userId);
    }

    private double collaborativeScore(long userId, Movie candidate) {
        Map<Long, Map<Long, Double>> ratingsByUser = dataStore.ratingsByUser();
        Map<Long, Double> targetRatings = ratingsByUser.getOrDefault(userId, Map.of());

        double weightedRating = 0.0;
        double totalSimilarity = 0.0;
        for (Map.Entry<Long, Map<Long, Double>> entry : ratingsByUser.entrySet()) {
            if (entry.getKey() == userId || !entry.getValue().containsKey(candidate.getId())) {
                continue;
            }
            double similarity = similarityService.cosineSimilarity(targetRatings, entry.getValue());
            if (similarity <= 0.0) {
                continue;
            }
            weightedRating += similarity * entry.getValue().get(candidate.getId());
            totalSimilarity += similarity;
        }

        if (totalSimilarity == 0.0) {
            return candidate.getAverageRating() / 5.0 * 0.65;
        }
        return clamp((weightedRating / totalSimilarity) / 5.0);
    }

    private double contentScore(UserProfile profile, Movie movie) {
        double genreScore = weightedOverlap(profile.getPreferredGenres(), movie.getGenres());
        double tagScore = weightedOverlap(profile.getPreferredTags(), movie.getTags());
        double actorScore = profile.getPreferredActors().isEmpty()
                ? 0.0
                : similarityService.jaccardSimilarity(
                        new LinkedHashSet<>(profile.getPreferredActors()),
                        new LinkedHashSet<>(movie.getActors())
                );
        return clamp(0.50 * genreScore + 0.35 * tagScore + 0.15 * actorScore);
    }

    private double weightedOverlap(Map<String, Double> preferences, List<String> candidateFeatures) {
        if (preferences.isEmpty()) {
            return 0.0;
        }
        double score = 0.0;
        for (String feature : candidateFeatures) {
            score += preferences.getOrDefault(feature, 0.0);
        }
        return clamp(score);
    }

    private double decisionTreeScore(DecisionResult decision, UserProfile profile, Movie movie) {
        String label = decision.getLabel();
        boolean directMatch = movie.getGenres().contains(label)
                || movie.getSubgenres().contains(label)
                || movie.getTags().contains(label);
        if (directMatch) {
            return 1.0;
        }
        boolean profileMatch = movie.getGenres().stream().anyMatch(profile.getPreferredGenres()::containsKey);
        return profileMatch ? 0.62 : 0.22;
    }

    private double popularityRecencyScore(Movie movie) {
        double ratingSignal = movie.getAverageRating() / 5.0;
        double recencySignal = Math.min(1.0, Math.max(0.0, (movie.getYear() - 2020) / 5.0));
        return clamp(0.62 * ratingSignal + 0.25 * movie.getPopularityScore() + 0.13 * recencySignal);
    }

    private String explanation(UserProfile profile, Movie movie, DecisionResult decision, Map<String, Double> components) {
        List<String> matchedGenres = movie.getGenres().stream()
                .filter(profile.getPreferredGenres()::containsKey)
                .toList();
        List<String> matchedTags = movie.getTags().stream()
                .filter(profile.getPreferredTags()::containsKey)
                .toList();

        String genreText = matchedGenres.isEmpty() ? "explora un genero complementario" : "coincide con generos preferidos " + matchedGenres;
        String tagText = matchedTags.isEmpty() ? "aporta variedad de tags" : "comparte tags " + matchedTags;
        return genreText + "; " + tagText + ". "
                + decision.getExplanation()
                + " Pesos aplicados: colaborativo 45%, contenido 30%, arbol 15%, popularidad/recencia 10%. "
                + "Componentes=" + components;
    }

    private double clamp(double value) {
        return Math.max(0.0, Math.min(1.0, value));
    }

    private double round(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }
}

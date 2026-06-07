package com.senati.streamflix.controller;

import com.senati.streamflix.model.Movie;
import com.senati.streamflix.model.Recommendation;
import com.senati.streamflix.model.User;
import com.senati.streamflix.model.UserProfile;
import com.senati.streamflix.service.CatalogDataStore;
import com.senati.streamflix.service.MetricsService;
import com.senati.streamflix.service.RecommendationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RecommendationController {
    private final RecommendationService recommendationService;
    private final MetricsService metricsService;
    private final CatalogDataStore dataStore;

    public RecommendationController(RecommendationService recommendationService, MetricsService metricsService,
                                    CatalogDataStore dataStore) {
        this.recommendationService = recommendationService;
        this.metricsService = metricsService;
        this.dataStore = dataStore;
    }

    @GetMapping("/recommendations/{userId}")
    public List<Recommendation> recommendations(@PathVariable long userId) {
        return recommendationService.recommend(userId);
    }

    @GetMapping("/metrics")
    public Map<String, Object> metrics() {
        return metricsService.report();
    }

    @GetMapping("/movies")
    public List<Movie> movies() {
        return dataStore.getMovies();
    }

    @GetMapping("/users")
    public List<User> users() {
        return dataStore.getUsers();
    }

    @GetMapping("/users/{userId}/profile")
    public UserProfile profile(@PathVariable long userId) {
        return recommendationService.profile(userId);
    }
}

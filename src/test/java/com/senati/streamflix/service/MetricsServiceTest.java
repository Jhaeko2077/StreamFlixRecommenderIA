package com.senati.streamflix.service;

import com.senati.streamflix.model.Movie;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MetricsServiceTest {
    private final MetricsService metricsService = new MetricsService(null, new SimilarityService());

    @Test
    void calculatesRegressionAndRankingMetrics() {
        List<Double> actual = List.of(5.0, 4.0, 3.0);
        List<Double> predicted = List.of(4.0, 4.0, 2.0);
        List<Long> recommended = List.of(101L, 102L, 103L, 104L);
        Set<Long> relevant = Set.of(101L, 103L, 105L);

        assertEquals(0.816, metricsService.rmse(actual, predicted), 0.001);
        assertEquals(0.667, metricsService.mae(actual, predicted), 0.001);
        assertEquals(0.5, metricsService.precisionAtK(recommended, relevant, 4), 0.001);
        assertEquals(0.667, metricsService.recallAtK(recommended, relevant, 4), 0.001);
    }

    @Test
    void calculatesCoverageAndDiversity() {
        Movie first = new Movie(1, "A", 2024, List.of("Sci-Fi"), List.of("Space"), List.of("future"), List.of(), 4.0, 0.8, "#111");
        Movie second = new Movie(2, "B", 2024, List.of("Comedy"), List.of("Workplace"), List.of("optimistic"), List.of(), 4.0, 0.8, "#222");

        assertEquals(0.5, metricsService.coverage(Set.of(1L, 2L), 4), 0.001);
        assertEquals(1.0, metricsService.diversity(List.of(first, second)), 0.001);
    }
}

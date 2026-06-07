package com.senati.streamflix.service;

import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SimilarityServiceTest {
    private final SimilarityService similarityService = new SimilarityService();

    @Test
    void calculatesCosineSimilarityForRatingVectors() {
        double similarity = similarityService.cosineSimilarity(
                Map.of(101L, 5.0, 102L, 0.0, 103L, 3.0),
                Map.of(101L, 4.0, 102L, 0.0, 103L, 3.0)
        );

        assertEquals(0.995, similarity, 0.001);
    }

    @Test
    void calculatesJaccardSimilarityForMovieFeatures() {
        double similarity = similarityService.jaccardSimilarity(
                Set.of("Sci-Fi", "future", "space"),
                Set.of("Sci-Fi", "future", "technology")
        );

        assertEquals(0.5, similarity, 0.001);
    }
}

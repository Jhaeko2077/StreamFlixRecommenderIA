package com.senati.streamflix.service;

import com.senati.streamflix.model.Recommendation;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class RecommendationServiceTest {
    @Autowired
    private RecommendationService recommendationService;

    @Test
    void generatesTop10RecommendationsWithScoresAndExplanations() {
        List<Recommendation> recommendations = recommendationService.recommend(1L);

        assertTrue(recommendations.size() <= 10);
        assertFalse(recommendations.isEmpty());
        assertTrue(recommendations.get(0).getScore() > 0.0);
        assertTrue(recommendations.get(0).getExplanation().contains("Pesos aplicados"));
        assertTrue(recommendations.get(0).getComponentScores().containsKey("collaborativeFiltering"));
    }
}

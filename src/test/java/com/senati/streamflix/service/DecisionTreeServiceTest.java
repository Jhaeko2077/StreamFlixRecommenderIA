package com.senati.streamflix.service;

import com.senati.streamflix.model.DecisionResult;
import com.senati.streamflix.model.UserProfile;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DecisionTreeServiceTest {
    private final DecisionTreeService decisionTreeService = new DecisionTreeService();

    @Test
    void choosesSciFiForFrequentLongSessionsWithSciFiPreference() {
        UserProfile profile = new UserProfile();
        profile.setMonthlyFrequency(6);
        profile.setAverageWatchMinutes(115);
        profile.setAverageRating(4.6);
        profile.setPreferredGenres(new LinkedHashMap<>(Map.of("Sci-Fi", 0.7, "Action", 0.3)));

        DecisionResult result = decisionTreeService.classify(profile);

        assertEquals("Sci-Fi", result.getLabel());
        assertTrue(result.getExplanation().contains("ciencia ficcion"));
    }
}

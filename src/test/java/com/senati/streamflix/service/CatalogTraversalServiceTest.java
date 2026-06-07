package com.senati.streamflix.service;

import com.senati.streamflix.model.Movie;
import com.senati.streamflix.model.UserProfile;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CatalogTraversalServiceTest {
    private final CatalogTraversalService traversalService = new CatalogTraversalService();

    @Test
    void traversesCatalogRecursivelyWithoutDuplicates() {
        Movie movie = new Movie(1, "Viaje Alfa", 2024,
                List.of("Sci-Fi", "Action"),
                List.of("Space", "Survival"),
                List.of("future", "space"),
                List.of("Actor Uno"),
                4.5,
                0.8,
                "#123456");
        UserProfile profile = new UserProfile();
        profile.setPreferredGenres(new LinkedHashMap<>(Map.of("Sci-Fi", 1.0)));

        List<Movie> movies = traversalService.traverseCatalog(List.of(movie), profile, 3);

        assertEquals(1, movies.size());
        assertEquals(1L, movies.get(0).getId());
    }
}

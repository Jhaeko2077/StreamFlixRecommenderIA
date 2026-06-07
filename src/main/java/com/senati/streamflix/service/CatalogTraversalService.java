package com.senati.streamflix.service;

import com.senati.streamflix.model.Movie;
import com.senati.streamflix.model.UserProfile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class CatalogTraversalService {

    public List<Movie> traverseCatalog(List<Movie> movies, UserProfile profile, int maxDepth) {
        CatalogNode root = buildHierarchy(movies);
        List<Movie> result = new ArrayList<>();
        collectRecursive(root, profile, 0, maxDepth, new LinkedHashSet<>(), result);
        return result;
    }

    private CatalogNode buildHierarchy(List<Movie> movies) {
        CatalogNode root = new CatalogNode("catalogo");
        for (Movie movie : movies) {
            for (String genre : movie.getGenres()) {
                CatalogNode genreNode = root.children.computeIfAbsent(genre, CatalogNode::new);
                List<String> subgenres = movie.getSubgenres().isEmpty() ? List.of("General") : movie.getSubgenres();
                for (String subgenre : subgenres) {
                    genreNode.children.computeIfAbsent(subgenre, CatalogNode::new).movies.add(movie);
                }
            }
        }
        return root;
    }

    private void collectRecursive(CatalogNode node, UserProfile profile, int depth, int maxDepth, Set<Long> seen, List<Movie> result) {
        if (depth > maxDepth) {
            return;
        }
        for (Movie movie : node.movies) {
            if (seen.add(movie.getId()) && matchesProfile(movie, profile)) {
                result.add(movie);
            }
        }
        for (CatalogNode child : node.children.values()) {
            collectRecursive(child, profile, depth + 1, maxDepth, seen, result);
        }
    }

    private boolean matchesProfile(Movie movie, UserProfile profile) {
        if (profile.getPreferredGenres().isEmpty() && profile.getPreferredTags().isEmpty()) {
            return true;
        }
        return movie.getGenres().stream().anyMatch(profile.getPreferredGenres()::containsKey)
                || movie.getTags().stream().anyMatch(profile.getPreferredTags()::containsKey);
    }

    private static class CatalogNode {
        private final String name;
        private final Map<String, CatalogNode> children = new LinkedHashMap<>();
        private final List<Movie> movies = new ArrayList<>();

        private CatalogNode(String name) {
            this.name = name;
        }
    }
}

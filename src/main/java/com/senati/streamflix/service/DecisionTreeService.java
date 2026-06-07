package com.senati.streamflix.service;

import com.senati.streamflix.model.DecisionResult;
import com.senati.streamflix.model.UserProfile;
import org.springframework.stereotype.Service;

import java.util.function.Predicate;

@Service
public class DecisionTreeService {
    private final DecisionNode root;

    public DecisionTreeService() {
        this.root = buildDecisionTree();
    }

    public DecisionResult classify(UserProfile profile) {
        return root.evaluate(profile);
    }

    private DecisionNode buildDecisionTree() {
        DecisionNode sciFiFrequent = DecisionNode.decision(
                profile -> profile.getPreferredGenres().containsKey("Sci-Fi"),
                DecisionNode.leaf("Sci-Fi", "Arbol: consumo frecuente y alta afinidad por ciencia ficcion."),
                DecisionNode.leaf("Action", "Arbol: consumo frecuente, conviene una pelicula dinamica.")
        );

        DecisionNode longSession = DecisionNode.decision(
                profile -> profile.getAverageWatchMinutes() >= 100,
                sciFiFrequent,
                DecisionNode.leaf("Comedy", "Arbol: sesiones cortas, se prioriza una experiencia ligera.")
        );

        DecisionNode highRating = DecisionNode.decision(
                profile -> profile.getAverageRating() >= 4.4,
                DecisionNode.leaf("Drama", "Arbol: rating promedio alto, se sugiere contenido narrativo de calidad."),
                DecisionNode.leaf("Thriller", "Arbol: rating moderado, se busca mayor enganche con misterio.")
        );

        return DecisionNode.decision(
                profile -> profile.getMonthlyFrequency() >= 3,
                longSession,
                highRating
        );
    }

    private static class DecisionNode {
        private final Predicate<UserProfile> condition;
        private final DecisionNode yesNode;
        private final DecisionNode noNode;
        private final String label;
        private final String explanation;

        private DecisionNode(Predicate<UserProfile> condition, DecisionNode yesNode, DecisionNode noNode,
                             String label, String explanation) {
            this.condition = condition;
            this.yesNode = yesNode;
            this.noNode = noNode;
            this.label = label;
            this.explanation = explanation;
        }

        static DecisionNode decision(Predicate<UserProfile> condition, DecisionNode yesNode, DecisionNode noNode) {
            return new DecisionNode(condition, yesNode, noNode, null, null);
        }

        static DecisionNode leaf(String label, String explanation) {
            return new DecisionNode(null, null, null, label, explanation);
        }

        DecisionResult evaluate(UserProfile profile) {
            if (label != null) {
                return new DecisionResult(label, explanation);
            }
            return condition.test(profile) ? yesNode.evaluate(profile) : noNode.evaluate(profile);
        }
    }
}

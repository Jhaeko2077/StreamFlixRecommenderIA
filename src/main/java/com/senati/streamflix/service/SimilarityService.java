package com.senati.streamflix.service;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Service
public class SimilarityService {

    public double cosineSimilarity(Map<Long, Double> left, Map<Long, Double> right) {
        Set<Long> allKeys = new HashSet<>();
        allKeys.addAll(left.keySet());
        allKeys.addAll(right.keySet());

        double dot = 0.0;
        double leftNorm = 0.0;
        double rightNorm = 0.0;

        for (Long key : allKeys) {
            double leftValue = left.getOrDefault(key, 0.0);
            double rightValue = right.getOrDefault(key, 0.0);
            dot += leftValue * rightValue;
            leftNorm += leftValue * leftValue;
            rightNorm += rightValue * rightValue;
        }

        if (leftNorm == 0.0 || rightNorm == 0.0) {
            return 0.0;
        }
        return dot / (Math.sqrt(leftNorm) * Math.sqrt(rightNorm));
    }

    public double jaccardSimilarity(Set<String> left, Set<String> right) {
        if (left.isEmpty() && right.isEmpty()) {
            return 1.0;
        }
        Set<String> intersection = new HashSet<>(left);
        intersection.retainAll(right);

        Set<String> union = new HashSet<>(left);
        union.addAll(right);
        if (union.isEmpty()) {
            return 0.0;
        }
        return (double) intersection.size() / union.size();
    }
}

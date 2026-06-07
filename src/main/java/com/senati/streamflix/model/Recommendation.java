package com.senati.streamflix.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class Recommendation {
    private long movieId;
    private String title;
    private int year;
    private double score;
    private String explanation;
    private Map<String, Double> componentScores = new LinkedHashMap<>();

    public Recommendation() {
    }

    public Recommendation(long movieId, String title, int year, double score, String explanation, Map<String, Double> componentScores) {
        this.movieId = movieId;
        this.title = title;
        this.year = year;
        this.score = score;
        this.explanation = explanation;
        this.componentScores = componentScores;
    }

    public long getMovieId() {
        return movieId;
    }

    public void setMovieId(long movieId) {
        this.movieId = movieId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public Map<String, Double> getComponentScores() {
        return componentScores;
    }

    public void setComponentScores(Map<String, Double> componentScores) {
        this.componentScores = componentScores;
    }
}

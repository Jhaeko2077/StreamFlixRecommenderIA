package com.senati.streamflix.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class UserProfile {
    private long userId;
    private String userName;
    private Map<String, Double> preferredGenres = new LinkedHashMap<>();
    private Map<String, Double> preferredTags = new LinkedHashMap<>();
    private List<String> preferredActors = new ArrayList<>();
    private double averageRating;
    private double averageWatchMinutes;
    private int monthlyFrequency;

    public UserProfile() {
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Map<String, Double> getPreferredGenres() {
        return preferredGenres;
    }

    public void setPreferredGenres(Map<String, Double> preferredGenres) {
        this.preferredGenres = preferredGenres;
    }

    public Map<String, Double> getPreferredTags() {
        return preferredTags;
    }

    public void setPreferredTags(Map<String, Double> preferredTags) {
        this.preferredTags = preferredTags;
    }

    public List<String> getPreferredActors() {
        return preferredActors;
    }

    public void setPreferredActors(List<String> preferredActors) {
        this.preferredActors = preferredActors;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }

    public double getAverageWatchMinutes() {
        return averageWatchMinutes;
    }

    public void setAverageWatchMinutes(double averageWatchMinutes) {
        this.averageWatchMinutes = averageWatchMinutes;
    }

    public int getMonthlyFrequency() {
        return monthlyFrequency;
    }

    public void setMonthlyFrequency(int monthlyFrequency) {
        this.monthlyFrequency = monthlyFrequency;
    }

    public String topGenre() {
        return preferredGenres.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Drama");
    }
}

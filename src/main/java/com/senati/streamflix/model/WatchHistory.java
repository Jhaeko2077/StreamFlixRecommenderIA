package com.senati.streamflix.model;

public class WatchHistory {
    private long id;
    private long userId;
    private long movieId;
    private int watchedMinutes;
    private double completionPercentage;
    private String watchedAt;

    public WatchHistory() {
    }

    public WatchHistory(long id, long userId, long movieId, int watchedMinutes, double completionPercentage, String watchedAt) {
        this.id = id;
        this.userId = userId;
        this.movieId = movieId;
        this.watchedMinutes = watchedMinutes;
        this.completionPercentage = completionPercentage;
        this.watchedAt = watchedAt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public long getMovieId() {
        return movieId;
    }

    public void setMovieId(long movieId) {
        this.movieId = movieId;
    }

    public int getWatchedMinutes() {
        return watchedMinutes;
    }

    public void setWatchedMinutes(int watchedMinutes) {
        this.watchedMinutes = watchedMinutes;
    }

    public double getCompletionPercentage() {
        return completionPercentage;
    }

    public void setCompletionPercentage(double completionPercentage) {
        this.completionPercentage = completionPercentage;
    }

    public String getWatchedAt() {
        return watchedAt;
    }

    public void setWatchedAt(String watchedAt) {
        this.watchedAt = watchedAt;
    }
}

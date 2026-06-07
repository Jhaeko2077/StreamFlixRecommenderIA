package com.senati.streamflix.model;

public class Rating {
    private long id;
    private long userId;
    private long movieId;
    private double value;
    private String ratedAt;

    public Rating() {
    }

    public Rating(long id, long userId, long movieId, double value, String ratedAt) {
        this.id = id;
        this.userId = userId;
        this.movieId = movieId;
        this.value = value;
        this.ratedAt = ratedAt;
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

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public String getRatedAt() {
        return ratedAt;
    }

    public void setRatedAt(String ratedAt) {
        this.ratedAt = ratedAt;
    }
}

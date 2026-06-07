package com.senati.streamflix.model;

public class Favorite {
    private long userId;
    private long movieId;

    public Favorite() {
    }

    public Favorite(long userId, long movieId) {
        this.userId = userId;
        this.movieId = movieId;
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
}

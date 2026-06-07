package com.senati.streamflix.model;

public class WatchTime {
    private long userId;
    private long movieId;
    private int minutes;

    public WatchTime() {
    }

    public WatchTime(long userId, long movieId, int minutes) {
        this.userId = userId;
        this.movieId = movieId;
        this.minutes = minutes;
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

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }
}

package com.senati.streamflix.model;

import java.util.ArrayList;
import java.util.List;

public class Movie {
    private long id;
    private String title;
    private int year;
    private List<String> genres = new ArrayList<>();
    private List<String> subgenres = new ArrayList<>();
    private List<String> tags = new ArrayList<>();
    private List<String> actors = new ArrayList<>();
    private double averageRating;
    private double popularityScore;
    private String posterColor;

    public Movie() {
    }

    public Movie(long id, String title, int year, List<String> genres, List<String> subgenres, List<String> tags,
                 List<String> actors, double averageRating, double popularityScore, String posterColor) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.genres = genres;
        this.subgenres = subgenres;
        this.tags = tags;
        this.actors = actors;
        this.averageRating = averageRating;
        this.popularityScore = popularityScore;
        this.posterColor = posterColor;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public List<String> getSubgenres() {
        return subgenres;
    }

    public void setSubgenres(List<String> subgenres) {
        this.subgenres = subgenres;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public List<String> getActors() {
        return actors;
    }

    public void setActors(List<String> actors) {
        this.actors = actors;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }

    public double getPopularityScore() {
        return popularityScore;
    }

    public void setPopularityScore(double popularityScore) {
        this.popularityScore = popularityScore;
    }

    public String getPosterColor() {
        return posterColor;
    }

    public void setPosterColor(String posterColor) {
        this.posterColor = posterColor;
    }
}

package com.example.movie_AI.dtos;



public class MovieRequestDTO {
    private String title;
    private double rating;
    private String mood;

    public MovieRequestDTO() {
    }

    public String getTitle() {
        return title;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

}


package com.example.movie_AI.repository;

import com.example.movie_AI.models.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Optional<Movie> findByTitle(String title);

    List<Movie> findAllMoviesByRating(double rating);

    List<Movie> findMoviesByMood(String mood);
}

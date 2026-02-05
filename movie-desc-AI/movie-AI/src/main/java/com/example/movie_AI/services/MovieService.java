package com.example.movie_AI.services;



import com.example.movie_AI.models.Movie;
import com.example.movie_AI.repository.MovieRepository;
import org.apache.http.HttpException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final GeminiService geminiService;

    public MovieService(MovieRepository movieRepository,
                        GeminiService geminiService) {
        this.movieRepository = movieRepository;
        this.geminiService = geminiService;
    }

    public Movie addMovie(String title, double rating) throws HttpException, IOException {

        String description = geminiService.generateMovieDescription(title, rating);


        Movie movie = new Movie();
        movie.setTitle(title);
        movie.setRating(rating);
        movie.setDescription(description);


        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Optional<Movie> findMovieById(Long id){
        return movieRepository.findById(id);
    }

    // Find by title
    public Optional<Movie> findMovieByTitle(String title) {
        return movieRepository.findByTitle(title);
    }

    public List<Movie> findAllMoviesByRating(double rating) {
        return movieRepository.findAllMoviesByRating(rating);
    }


}

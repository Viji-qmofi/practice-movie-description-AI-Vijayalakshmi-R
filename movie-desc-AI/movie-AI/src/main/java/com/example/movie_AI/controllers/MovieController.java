package com.example.movie_AI.controllers;


import com.example.movie_AI.dtos.MovieRequestDTO;
import com.example.movie_AI.dtos.MovieResponseDTO;
import com.example.movie_AI.models.Movie;
import com.example.movie_AI.services.GeminiService;
import com.example.movie_AI.services.MovieService;
import org.apache.http.HttpException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/movies")
// to connect to front-end React -> @CrossOrigin(origins = "http://localhost:3000")
public class MovieController {

    private final MovieService movieService;
    private final GeminiService geminiService;

    public MovieController(MovieService movieService, GeminiService geminiService) {
        this.movieService = movieService;
        this.geminiService = geminiService;
    }

    // Add movie
    @PostMapping
    public ResponseEntity<MovieResponseDTO<Movie>> addMovie(
            @RequestBody MovieRequestDTO request
    ) throws HttpException, IOException {

        Movie savedMovie = movieService.addMovie(
                request.getTitle(),
                request.getRating()
        );

        URI location = URI.create("/api/movies/" + savedMovie.getId());

        return ResponseEntity
                .created(location) // sets 201 + Location header
                .body(new MovieResponseDTO<>("Movie created successfully", savedMovie));
    }


    // View all movies
    @GetMapping
    public List<Movie> getMovies() {
        return movieService.getAllMovies();
    }

    // Find movie by ID
    @GetMapping("/{id}")
    public ResponseEntity<Movie> findMovieById(@PathVariable Long id) {
        return movieService.findMovieById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Find movie by title
    @GetMapping("/title/{title}")
    public ResponseEntity<MovieResponseDTO<Optional<Movie>>> findMovieByTitle(@PathVariable String title) {
        Optional<Movie> movie =  movieService.findMovieByTitle(title);

        if (movie.isEmpty()) {
            // Return 404 with descriptive message
            return ResponseEntity.status(404)
                    .body(new MovieResponseDTO<>("No movies found with title " + title, null));
        }

        // Return 200 OK with message and data
        return ResponseEntity.ok(new MovieResponseDTO<>("Successfully retrieved the movie ", movie));

    }

    // List movies by rating
    @GetMapping("/rating/{rating}")
    public ResponseEntity<MovieResponseDTO<List<Movie>>> getMoviesByRating(@PathVariable double rating) {
        List<Movie> movies = movieService.findAllMoviesByRating(rating);

        if (movies.isEmpty()) {
            // Return 404 with descriptive message
            return ResponseEntity.status(404)
                    .body(new MovieResponseDTO<>("No movies found with rating " + rating, null));
        }

        // Return 200 OK with message and data
        return ResponseEntity.ok(new MovieResponseDTO<>("Movies retrieved successfully", movies));
    }

    // Find movies by mood
//    @PostMapping("/mood")
//    public List<Movie> findMovieByMood(@RequestBody MovieRequestDTO request) throws HttpException, IOException {
//        return movieService.findMovieByMood(request.getMood());
//
//    }
    @PostMapping("/mood")
    public MovieResponseDTO<List<String>> recommendByMood(@RequestBody MovieRequestDTO request) throws HttpException, IOException {

        List<String> movies =
                geminiService.recommendMoviesByMood(request.getMood());

        return new MovieResponseDTO<List<String>>(request.getMood(), movies);
    }
}



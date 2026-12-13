package com.kalagrid.movie.controller;


import com.kalagrid.movie.dto.MovieRequest;
import com.kalagrid.movie.dto.MovieResponse;
import com.kalagrid.movie.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/movies")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;

    // Add Movie
    @PostMapping
    public ResponseEntity<MovieResponse> addMovie(@RequestBody MovieRequest request) { // Added @Valid

        return ResponseEntity
                .status(HttpStatus.CREATED) // Changed to 201 Created
                .body(movieService.addMovie(request));
    }

    // Get All Movies
    @GetMapping
    public ResponseEntity<List<MovieResponse>> getAllMovies() {
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    // Get Movie By ID
    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> getMovieById(@PathVariable Long id) {
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    // Update Movie
    @PutMapping("/{id}")
    public ResponseEntity<MovieResponse> updateMovie(@PathVariable Long id, @RequestBody MovieRequest request) { // Added @Valid

        return ResponseEntity.ok(movieService.updateMovie(id, request));
    }

    // Delete Movie
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {

        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }

    // Search Movie By Title
    @GetMapping("/search")
    public ResponseEntity<List<MovieResponse>> searchByTitle(@RequestParam String title) {
        return ResponseEntity.ok(movieService.searchByTitle(title));
    }

    // Find Movies By Genre
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<MovieResponse>> searchByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(movieService.searchByGenre(genre));
    }

    // Find Movies By Language
    @GetMapping("/language/{language}")
    public ResponseEntity<List<MovieResponse>> searchByLanguage(@PathVariable String language) {
        return ResponseEntity.ok(movieService.searchByLanguage(language));
    }
}

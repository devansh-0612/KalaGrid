package com.kalagrid.movie.service;

import com.kalagrid.movie.dto.MovieRequest;
import com.kalagrid.movie.dto.MovieResponse;
import com.kalagrid.movie.entity.Movie;
import com.kalagrid.movie.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    //Add Movie
    @Transactional
    public MovieResponse addMovie(MovieRequest request)
    {
        Movie movie=Movie.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .genre(request.getGenre())
                .language(request.getLanguage())
                .durationMinutes(request.getDurationMinutes())
                .rating(request.getRating())
                .releasedDate(request.getReleasedDate())
                .posterUrl(request.getPosterUrl())
                .build();

        Movie savedMovie= movieRepository.save(movie);
        
        return mapToResponse(savedMovie);
    }


    //Get Movie by ID
    @Transactional(readOnly = true)
    public MovieResponse getMovieById(Long id)
    {
        Movie movie=movieRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Movie not found with Id: "+id));

        return mapToResponse(movie);
    }


    //Get all movies
    @Transactional(readOnly = true)
    public List<MovieResponse> getAllMovies()
    {
        return movieRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    //Update Movie
    @Transactional
    public MovieResponse updateMovie(Long id, MovieRequest request)
    {
        Movie existingMovie=movieRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Movie not found with ID: "+id));

        existingMovie.setTitle(request.getTitle());
        existingMovie.setDescription(request.getDescription());
        existingMovie.setGenre(request.getGenre());
        existingMovie.setLanguage(request.getLanguage());
        existingMovie.setRating(request.getRating());
        existingMovie.setDurationMinutes(request.getDurationMinutes());
        existingMovie.setPosterUrl(request.getPosterUrl());
        existingMovie.setReleasedDate(request.getReleasedDate());

        Movie updatedmovie=movieRepository.save(existingMovie);

        return mapToResponse(updatedmovie);
    }


    //Delete Movie
    @Transactional
    public void deleteMovie(Long id)
    {
        Movie movie=movieRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Movie not found with ID: "+id));

        movieRepository.delete(movie);
    }


    //Find by title
    @Transactional(readOnly = true)
    public List<MovieResponse> searchByTitle(String title)
    {
        return movieRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    //Find by genre
    @Transactional(readOnly = true)
    public List<MovieResponse> searchByGenre(String genre)
    {
        return movieRepository.findByGenre(genre)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    //Find by language
    @Transactional(readOnly = true)
    public List<MovieResponse> searchByLanguage(String language)
    {
        return movieRepository.findByLanguage(language)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }




    private MovieResponse mapToResponse(Movie movie) {
        return new MovieResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getGenre(),
                movie.getLanguage(),
                movie.getDurationMinutes(),
                movie.getRating(),
                movie.getReleasedDate(),
                movie.getPosterUrl()
        );
    }
}

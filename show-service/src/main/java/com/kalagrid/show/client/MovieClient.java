package com.kalagrid.show.client;

import com.kalagrid.show.dto.MovieResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MOVIE-SERVICE")
public interface MovieClient {
    @GetMapping("/api/movies/{id}")
    MovieResponse getMovieById(@PathVariable("id") Long id);
}

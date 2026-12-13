package com.kalagrid.screen.client;

import com.kalagrid.screen.dto.TheaterResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "THEATER-SERVICE")
public interface TheaterClient {
    @GetMapping("/api/theaters/{id}")
    TheaterResponse getTheaterById(@PathVariable("id") Long id);
}

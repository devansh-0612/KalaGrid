package com.kalagrid.theater.client;


import com.kalagrid.theater.dto.CityResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "CITY-SERVICE")
public interface CityClient {

    @GetMapping("/api/cities/{id}")
    CityResponse getCityById(@PathVariable("id") Long id);
}

package com.kalagrid.city.controller;

import com.kalagrid.city.dto.CityRequest;
import com.kalagrid.city.dto.CityResponse;
import com.kalagrid.city.service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cities")
@RequiredArgsConstructor
public class CityController {
    private final CityService cityService;

    // Add City
    @PostMapping
    public ResponseEntity<CityResponse> addCity(@RequestBody CityRequest request) {

        return ResponseEntity.ok(
                cityService.addCity(request)
        );
    }

    // Get All Cities
    @GetMapping
    public ResponseEntity<List<CityResponse>> getAllCities() {

        return ResponseEntity.ok(
                cityService.getAllCities()
        );
    }

    // Get City By ID
    @GetMapping("/{id}")
    public ResponseEntity<CityResponse> getCityById(@PathVariable Long id) {

        return ResponseEntity.ok(cityService.getCityById(id)
        );
    }

    // Get City By Name
    @GetMapping("/name/{name}")
    public ResponseEntity<CityResponse> getCityByName(@PathVariable String name) {

        return ResponseEntity.ok(
                cityService.getCityByName(name)
        );
    }

    // Update City
    @PutMapping("/{id}")
    public ResponseEntity<CityResponse> updateCity(@PathVariable Long id, @RequestBody CityRequest request) {

        return ResponseEntity.ok(
                cityService.updateCity(id, request)
        );
    }

    // Delete City
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCity(@PathVariable Long id) {

        cityService.deleteCity(id);

        return ResponseEntity.noContent().build();
    }
}

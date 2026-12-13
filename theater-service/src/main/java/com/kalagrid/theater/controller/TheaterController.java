package com.kalagrid.theater.controller;

import com.kalagrid.theater.dto.TheaterRequest;
import com.kalagrid.theater.dto.TheaterResponse;
import com.kalagrid.theater.service.TheaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
@RequiredArgsConstructor
public class TheaterController {
    private final TheaterService theaterService;

    // Add Theater
    @PostMapping
    public ResponseEntity<TheaterResponse> addTheater(
            @RequestBody TheaterRequest request) {

        return ResponseEntity.ok(
                theaterService.addTheater(request)
        );
    }

    // Get All Theaters
    @GetMapping
    public ResponseEntity<List<TheaterResponse>> getAllTheaters() {

        return ResponseEntity.ok(
                theaterService.getAllTheaters()
        );
    }

    // Get Theater By ID
    @GetMapping("/{id}")
    public ResponseEntity<TheaterResponse> getTheaterById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                theaterService.getTheaterById(id)
        );
    }

    // Get Theaters By City
    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<TheaterResponse>> getTheatersByCity(
            @PathVariable Long cityId) {

        return ResponseEntity.ok(
                theaterService.getTheatersByCity(cityId)
        );
    }

    // Get Active Theaters
    @GetMapping("/active")
    public ResponseEntity<List<TheaterResponse>> getActiveTheaters() {

        return ResponseEntity.ok(
                theaterService.getActiveTheaters()
        );
    }

    // Get Active Theaters By City
    @GetMapping("/city/{cityId}/active")
    public ResponseEntity<List<TheaterResponse>> getActiveTheatersByCity(
            @PathVariable Long cityId) {

        return ResponseEntity.ok(
                theaterService.getActiveTheatersByCity(cityId)
        );
    }

    // Update Theater
    @PutMapping("/{id}")
    public ResponseEntity<TheaterResponse> updateTheater(
            @PathVariable Long id,
            @RequestBody TheaterRequest request) {

        return ResponseEntity.ok(
                theaterService.updateTheater(id, request)
        );
    }

    // Delete Theater
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTheater(
            @PathVariable Long id) {

        theaterService.deleteTheater(id);

        return ResponseEntity.noContent().build();
    }
}

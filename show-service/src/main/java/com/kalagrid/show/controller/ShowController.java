package com.kalagrid.show.controller;

import com.kalagrid.show.dto.ShowRequest;
import com.kalagrid.show.dto.ShowResponse;
import com.kalagrid.show.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/shows")
@RequiredArgsConstructor
public class ShowController {
    private final ShowService showService;

    // Add Show
    @PostMapping
    public ResponseEntity<ShowResponse> addShow(
            @RequestBody ShowRequest request) {

        return ResponseEntity.ok(
                showService.addShow(request)
        );
    }

    // Get All Shows
    @GetMapping
    public ResponseEntity<List<ShowResponse>> getAllShows() {

        return ResponseEntity.ok(
                showService.getAllShows()
        );
    }

    // Get Show By ID
    @GetMapping("/{id}")
    public ResponseEntity<ShowResponse> getShowById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                showService.getShowById(id)
        );
    }

    // Get Shows By Movie
    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<ShowResponse>> getShowsByMovie(
            @PathVariable Long movieId) {

        return ResponseEntity.ok(
                showService.getShowsByMovie(movieId)
        );
    }

    // Get Shows By Screen
    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<ShowResponse>> getShowsByScreen(
            @PathVariable Long screenId) {

        return ResponseEntity.ok(
                showService.getShowsByScreen(screenId)
        );
    }

    // Get Shows By Date
    @GetMapping("/date/{date}")
    public ResponseEntity<List<ShowResponse>> getShowsByDate(
            @PathVariable("date") LocalDate date) {

        return ResponseEntity.ok(
                showService.getShowsByDate(date)
        );
    }

    // Get Shows By Screen And Date
    @GetMapping("/screen/{screenId}/date/{date}")
    public ResponseEntity<List<ShowResponse>> getShowsByScreenAndDate(
            @PathVariable Long screenId,
            @PathVariable LocalDate date) {

        return ResponseEntity.ok(
                showService.getShowsByScreenAndDate(
                        screenId,
                        date
                )
        );
    }

    // Get Active Shows By Screen And Date
    @GetMapping("/screen/{screenId}/date/{date}/active")
    public ResponseEntity<List<ShowResponse>> getActiveShowsByScreenAndDate(@PathVariable Long screenId, @PathVariable LocalDate date) {

        return ResponseEntity.ok(
                showService.getActiveShowsByScreenAndDate(
                        screenId,
                        date
                )
        );
    }

    // Update Show
    @PutMapping("/{id}")
    public ResponseEntity<ShowResponse> updateShow(@PathVariable Long id, @RequestBody ShowRequest request) {

        return ResponseEntity.ok(
                showService.updateShow(id, request)
        );
    }

    // Delete Show
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long id) {

        showService.deleteShow(id);

        return ResponseEntity.noContent().build();
    }
}

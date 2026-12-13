package com.kalagrid.screen.controller;

import com.kalagrid.screen.dto.ScreenRequest;
import com.kalagrid.screen.dto.ScreenResponse;
import com.kalagrid.screen.service.ScreenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/screens")
@RequiredArgsConstructor
public class ScreenController {
    private final ScreenService screenService;

    // Add Screen
    @PostMapping
    public ResponseEntity<ScreenResponse> addScreen(@RequestBody ScreenRequest request) {
        return ResponseEntity.ok(screenService.addScreen(request));
    }

    // Get All Screens
    @GetMapping
    public ResponseEntity<List<ScreenResponse>> getAllScreens() {
        return ResponseEntity.ok(screenService.getAllScreens());
    }

    // Get Screen By ID
    @GetMapping("/{id}")
    public ResponseEntity<ScreenResponse> getScreenById(@PathVariable Long id) {
        return ResponseEntity.ok(screenService.getScreenById(id));
    }

    // Get Screens By Theater
    @GetMapping("/theater/{theaterId}")
    public ResponseEntity<List<ScreenResponse>> getScreensByTheater(@PathVariable Long theaterId) {
        return ResponseEntity.ok(screenService.getScreensByTheater(theaterId));
    }

    // Get Active Screens
    @GetMapping("/active")
    public ResponseEntity<List<ScreenResponse>> getActiveScreens() {
        return ResponseEntity.ok(screenService.getActiveScreens());
    }

    // Get Active Screens By Theater
    @GetMapping("/theater/{theaterId}/active")
    public ResponseEntity<List<ScreenResponse>> getActiveScreensByTheater(@PathVariable Long theaterId) {
        return ResponseEntity.ok(screenService.getActiveScreensByTheater(theaterId));
    }

    // Update Screen
    @PutMapping("/{id}")
    public ResponseEntity<ScreenResponse> updateScreen(@PathVariable Long id, @RequestBody ScreenRequest request) {
        return ResponseEntity.ok(screenService.updateScreen(id, request));
    }

    // Delete Screen
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScreen(@PathVariable Long id) {
        screenService.deleteScreen(id);
        return ResponseEntity.noContent().build();
    }
}

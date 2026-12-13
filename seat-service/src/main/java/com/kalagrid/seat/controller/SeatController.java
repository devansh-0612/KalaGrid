package com.kalagrid.seat.controller;

import com.kalagrid.seat.dto.SeatRequest;
import com.kalagrid.seat.dto.SeatResponse;
import com.kalagrid.seat.service.SeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
@RequiredArgsConstructor
public class SeatController {
    private final SeatService seatService;

    // Add Seat
    @PostMapping
    public ResponseEntity<SeatResponse> addSeat(
            @RequestBody SeatRequest request) {

        return ResponseEntity.ok(
                seatService.addSeat(request)
        );
    }

    // Get All Seats
    @GetMapping
    public ResponseEntity<List<SeatResponse>> getAllSeats() {

        return ResponseEntity.ok(
                seatService.getAllSeats()
        );
    }

    // Get Seat By ID
    @GetMapping("/{id}")
    public ResponseEntity<SeatResponse> getSeatById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                seatService.getSeatById(id)
        );
    }

    // Get Seats By Screen
    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<SeatResponse>> getSeatsByScreen(
            @PathVariable Long screenId) {

        return ResponseEntity.ok(
                seatService.getSeatsByScreen(screenId)
        );
    }

    // Get Active Seats By Screen
    @GetMapping("/screen/{screenId}/active")
    public ResponseEntity<List<SeatResponse>> getActiveSeatsByScreen(
            @PathVariable Long screenId) {

        return ResponseEntity.ok(
                seatService.getActiveSeatsByScreen(screenId)
        );
    }

    // Update Seat
    @PutMapping("/{id}")
    public ResponseEntity<SeatResponse> updateSeat(
            @PathVariable Long id,
            @RequestBody SeatRequest request) {

        return ResponseEntity.ok(
                seatService.updateSeat(id, request)
        );
    }

    // Delete Seat
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeat(
            @PathVariable Long id) {

        seatService.deleteSeat(id);

        return ResponseEntity.noContent().build();
    }
}

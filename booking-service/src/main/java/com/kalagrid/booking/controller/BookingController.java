package com.kalagrid.booking.controller;

import com.kalagrid.booking.dto.BookingRequest;
import com.kalagrid.booking.dto.BookingResponse;
import com.kalagrid.booking.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;


    // Create Booking
    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @Valid @RequestBody BookingRequest request) {

        BookingResponse response =
                bookingService.createBooking(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    // Get Booking By ID
    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getBookingById(
            @PathVariable Long id) {

        BookingResponse response =
                bookingService.getBookingById(id);

        return ResponseEntity.ok(response);
    }


    // Get All Bookings
    @GetMapping
    public ResponseEntity<List<BookingResponse>> getAllBookings() {

        List<BookingResponse> response =
                bookingService.getAllBookings();

        return ResponseEntity.ok(response);
    }


    // Get Bookings By User
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingResponse>> getBookingsByUser(
            @PathVariable Long userId) {

        List<BookingResponse> response =
                bookingService.getBookingsByUser(userId);

        return ResponseEntity.ok(response);
    }


    // Get Bookings By Show
    @GetMapping("/show/{showId}")
    public ResponseEntity<List<BookingResponse>> getBookingsByShow(
            @PathVariable Long showId) {

        List<BookingResponse> response =
                bookingService.getBookingsByShow(showId);

        return ResponseEntity.ok(response);
    }


    // Cancel Booking
    @PutMapping("/{id}/cancel")
    public ResponseEntity<BookingResponse> cancelBooking(
            @PathVariable Long id) {

        BookingResponse response =
                bookingService.cancelBooking(id);

        return ResponseEntity.ok(response);
    }
}

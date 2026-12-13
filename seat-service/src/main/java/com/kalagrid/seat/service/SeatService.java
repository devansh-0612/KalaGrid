package com.kalagrid.seat.service;

import com.kalagrid.seat.client.ScreenClient;
import com.kalagrid.seat.dto.SeatRequest;
import com.kalagrid.seat.dto.SeatResponse;
import com.kalagrid.seat.entity.Seat;
import com.kalagrid.seat.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatService {
    private final SeatRepository seatRepository;
    private final ScreenClient screenClient;

    // Add Seat
    @Transactional
    public SeatResponse addSeat(SeatRequest request) {

        // Check whether screen exists
        screenClient.getScreenById(request.getScreenId());

        // Check duplicate seat
        if (seatRepository.existsByScreenIdAndSeatNumber(request.getScreenId(), request.getSeatNumber())) {

            throw new RuntimeException(
                    "Seat " + request.getSeatNumber()
                            + " already exists on screen ID: "
                            + request.getScreenId()
            );
        }

        Seat seat = Seat.builder()
                .screenId(request.getScreenId())
                .seatNumber(request.getSeatNumber())
                .row(request.getRow())
                .col(request.getCol())
                .seatType(request.getSeatType())
                .active(request.getActive() != null ? request.getActive() : true)
                .build();



        Seat savedSeat = seatRepository.save(seat);

        return mapToResponse(savedSeat);
    }

    // Get All Seats
    @Transactional(readOnly = true)
    public List<SeatResponse> getAllSeats() {

        return seatRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Seat By ID
    @Transactional(readOnly = true)
    public SeatResponse getSeatById(Long id) {

        Seat seat = seatRepository.findById(id).orElseThrow(() -> new RuntimeException("Seat not found with ID: " + id));

        return mapToResponse(seat);
    }

    // Get Seats By Screen
    @Transactional(readOnly = true)
    public List<SeatResponse> getSeatsByScreen(Long screenId) {

        // Check whether screen exists
        screenClient.getScreenById(screenId);

        return seatRepository.findByScreenId(screenId).stream().map(this::mapToResponse).toList();
    }

    // Get Active Seats By Screen
    @Transactional(readOnly = true)
    public List<SeatResponse> getActiveSeatsByScreen(Long screenId) {

        // Check whether screen exists
        screenClient.getScreenById(screenId);

        return seatRepository.findByScreenIdAndActiveTrue(screenId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Update Seat
    @Transactional
    public SeatResponse updateSeat(Long id, SeatRequest request) {

        Seat seat = seatRepository.findById(id).orElseThrow(() -> new RuntimeException("Seat not found with ID: " + id));

        // Check whether new screen exists
        screenClient.getScreenById(request.getScreenId());

        // Check duplicate seat
        // Only check if screen or seat number is being changed
        if ((!seat.getScreenId().equals(request.getScreenId())
                || !seat.getSeatNumber().equalsIgnoreCase(request.getSeatNumber()))
                && seatRepository.existsByScreenIdAndSeatNumber(
                request.getScreenId(),
                request.getSeatNumber())) {

            throw new RuntimeException(
                    "Seat " + request.getSeatNumber()
                            + " already exists on screen ID: "
                            + request.getScreenId()
            );
        }

        seat.setScreenId(request.getScreenId());
        seat.setSeatNumber(request.getSeatNumber());
        seat.setRow(request.getRow());
        seat.setCol(request.getCol());
        seat.setSeatType(request.getSeatType());

        // Update active only when provided
        if (request.getActive() != null) {
            seat.setActive(request.getActive());
        }

        Seat updatedSeat = seatRepository.save(seat);

        return mapToResponse(updatedSeat);
    }

    // Delete Seat
    @Transactional
    public void deleteSeat(Long id) {

        Seat seat = seatRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Seat not found with ID: " + id
                        ));

        seatRepository.delete(seat);
    }

    // Entity → Response DTO
    private SeatResponse mapToResponse(Seat seat) {

        return new SeatResponse(
                seat.getId(),
                seat.getScreenId(),
                seat.getSeatNumber(),
                seat.getRow(),
                seat.getCol(),
                seat.getSeatType(),
                seat.getActive()
        );
    }
}

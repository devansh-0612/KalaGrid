package com.kalagrid.booking.repository;

import com.kalagrid.booking.entity.SeatReservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SeatReservationRepository extends JpaRepository<SeatReservation, Long> {
    // Check whether a seat is currently reserved for a show
    boolean existsByShowIdAndSeatId(
            Long showId,
            Long seatId
    );

    // Get all reservations belonging to a booking
    List<SeatReservation> findByBookingId(
            Long bookingId
    );

    // Delete all reservations belonging to a booking
    void deleteByBookingId(
            Long bookingId
    );

    // Find reservations whose expiry time has passed
    List<SeatReservation> findByExpiresAtBefore(
            LocalDateTime currentTime
    );
}

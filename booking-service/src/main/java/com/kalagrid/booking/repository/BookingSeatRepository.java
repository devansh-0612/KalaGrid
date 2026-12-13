package com.kalagrid.booking.repository;

import com.kalagrid.booking.entity.BookingSeat;
import com.kalagrid.booking.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Long> {
    // Check whether a seat is unavailable for a particular show
    // PENDING and CONFIRMED bookings will be checked
    boolean existsByShowIdAndSeatIdAndBooking_BookingStatusIn(
            Long showId,
            Long seatId,
            List<BookingStatus> statuses
    );

    // Get all booking-seat records for a particular show
    List<BookingSeat> findByShowId(Long showId);

    // Get all seats belonging to a particular booking
    List<BookingSeat> findByBookingId(Long bookingId);

    // Get a particular seat booking for a show
    BookingSeat findByShowIdAndSeatId(
            Long showId,
            Long seatId
    );
}

package com.kalagrid.booking.repository;

import com.kalagrid.booking.entity.Booking;
import com.kalagrid.booking.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Get all bookings made by a user
    List<Booking> findByUserId(Long userId);

    // Get all bookings for a show
    List<Booking> findByShowId(Long showId);

    // Get user's bookings by status
    List<Booking> findByUserIdAndBookingStatus(
            Long userId,
            BookingStatus bookingStatus
    );

    // Get bookings for a show by status
    List<Booking> findByShowIdAndBookingStatus(
            Long showId,
            BookingStatus bookingStatus
    );
}

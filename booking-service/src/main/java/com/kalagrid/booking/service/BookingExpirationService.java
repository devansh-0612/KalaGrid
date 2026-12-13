package com.kalagrid.booking.service;

import com.kalagrid.booking.entity.Booking;
import com.kalagrid.booking.entity.SeatReservation;
import com.kalagrid.booking.enums.BookingStatus;
import com.kalagrid.booking.repository.BookingRepository;
import com.kalagrid.booking.repository.SeatReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingExpirationService {
    private final SeatReservationRepository seatReservationRepository;
    private final BookingRepository bookingRepository;


    @Scheduled(fixedRate = 60000)
    @Transactional
    public void expireBookings() {

        LocalDateTime now = LocalDateTime.now();

        List<SeatReservation> expiredReservations =
                seatReservationRepository
                        .findByExpiresAtBefore(now);


        for (SeatReservation reservation :
                expiredReservations) {

            Booking booking =
                    reservation.getBooking();

            // Only expire PENDING bookings
            if (booking.getBookingStatus() ==
                    BookingStatus.PENDING) {

                booking.setBookingStatus(
                        BookingStatus.EXPIRED
                );

                bookingRepository.save(booking);
            }
        }


        // Delete expired seat reservations
        if (!expiredReservations.isEmpty()) {

            seatReservationRepository
                    .deleteAll(expiredReservations);
        }
    }
}

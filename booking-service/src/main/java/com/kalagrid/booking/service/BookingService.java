package com.kalagrid.booking.service;

import com.kalagrid.booking.client.SeatClient;
import com.kalagrid.booking.client.ShowClient;
import com.kalagrid.booking.client.UserClient;
import com.kalagrid.booking.dto.*;
import com.kalagrid.booking.entity.Booking;
import com.kalagrid.booking.entity.BookingSeat;
import com.kalagrid.booking.entity.SeatReservation;
import com.kalagrid.booking.enums.BookingStatus;
import com.kalagrid.booking.repository.BookingRepository;
import com.kalagrid.booking.repository.BookingSeatRepository;
import com.kalagrid.booking.repository.SeatReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final SeatReservationRepository seatReservationRepository;

    private final UserClient userClient;
    private final ShowClient showClient;
    private final SeatClient seatClient;


    // =========================================================
    // CREATE BOOKING
    // =========================================================

    @Transactional
    public BookingResponse createBooking(BookingRequest request) {

        // 1. Check whether user exists
        UserResponse user =
                userClient.getUserById(request.getUserId());

        if (user == null) {
            throw new RuntimeException(
                    "User not found with ID: " + request.getUserId()
            );
        }


        // 2. Check whether show exists
        ShowResponse show =
                showClient.getShowById(request.getShowId());

        if (show == null) {
            throw new RuntimeException(
                    "Show not found with ID: " + request.getShowId()
            );
        }


        // 3. Check whether show is active
        if (!Boolean.TRUE.equals(show.getActive())) {
            throw new RuntimeException(
                    "Show is not active with ID: " + request.getShowId()
            );
        }


        // 4. Check duplicate seats in request
        Set<Long> uniqueSeatIds =
                new HashSet<>(request.getSeatIds());

        if (uniqueSeatIds.size() != request.getSeatIds().size()) {
            throw new RuntimeException(
                    "Duplicate seat IDs are not allowed"
            );
        }


        // 5. Validate seats and calculate total amount
        double totalAmount = 0.0;

        for (Long seatId : request.getSeatIds()) {

            // Get seat from Seat Service
            SeatResponse seat =
                    seatClient.getSeatById(seatId);

            if (seat == null) {
                throw new RuntimeException(
                        "Seat not found with ID: " + seatId
                );
            }


            // Check whether seat is active
            if (!Boolean.TRUE.equals(seat.getActive())) {
                throw new RuntimeException(
                        "Seat is not active: "
                                + seat.getSeatNumber()
                );
            }


            // Check whether seat belongs to show's screen
            if (!seat.getScreenId().equals(show.getScreenId())) {
                throw new RuntimeException(
                        "Seat " + seat.getSeatNumber()
                                + " does not belong to the screen "
                                + "of this show"
                );
            }


            // Check whether seat is currently reserved
            boolean unavailable =
                    seatReservationRepository
                            .existsByShowIdAndSeatId(
                                    request.getShowId(),
                                    seatId
                            );

            if (unavailable) {
                throw new RuntimeException(
                        "Seat " + seat.getSeatNumber()
                                + " is already reserved for this show"
                );
            }


            // Add show price for this seat
            totalAmount += show.getPrice();
        }


        // 6. Create Booking
        Booking booking = Booking.builder()
                .userId(request.getUserId())
                .showId(request.getShowId())
                .totalAmount(totalAmount)
                .bookingStatus(BookingStatus.PENDING)
                .bookingTime(LocalDateTime.now())
                .build();


        // 7. Create BookingSeat records
        for (Long seatId : request.getSeatIds()) {

            BookingSeat bookingSeat = BookingSeat.builder()
                    .booking(booking)
                    .showId(request.getShowId())
                    .seatId(seatId)
                    .price(show.getPrice())
                    .build();

            booking.getBookingSeats().add(bookingSeat);
        }


        // 8. Reservation time
        LocalDateTime reservedAt =
                LocalDateTime.now();

        LocalDateTime expiresAt =
                reservedAt.plusMinutes(10);


        // 9. Save Booking
        // CascadeType.ALL also saves BookingSeat records
        Booking savedBooking =
                bookingRepository.save(booking);


        // 10. Create Seat Reservations
        for (Long seatId : request.getSeatIds()) {

            SeatReservation reservation =
                    SeatReservation.builder()
                            .booking(savedBooking)
                            .showId(request.getShowId())
                            .seatId(seatId)
                            .reservedAt(reservedAt)
                            .expiresAt(expiresAt)
                            .build();

            seatReservationRepository.save(reservation);
        }


        // 11. Convert Entity → Response DTO
        return mapToResponse(savedBooking);
    }


    // =========================================================
    // GET BOOKING BY ID
    // =========================================================

    @Transactional(readOnly = true)
    public BookingResponse getBookingById(Long id) {

        Booking booking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found with ID: " + id
                                )
                        );

        return mapToResponse(booking);
    }


    // =========================================================
    // GET ALL BOOKINGS
    // =========================================================

    @Transactional(readOnly = true)
    public List<BookingResponse> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // =========================================================
    // GET BOOKINGS BY USER
    // =========================================================

    @Transactional(readOnly = true)
    public List<BookingResponse> getBookingsByUser(Long userId) {

        // Check whether user exists
        UserResponse user =
                userClient.getUserById(userId);

        if (user == null) {
            throw new RuntimeException(
                    "User not found with ID: " + userId
            );
        }

        return bookingRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // =========================================================
    // GET BOOKINGS BY SHOW
    // =========================================================

    @Transactional(readOnly = true)
    public List<BookingResponse> getBookingsByShow(Long showId) {

        // Check whether show exists
        ShowResponse show =
                showClient.getShowById(showId);

        if (show == null) {
            throw new RuntimeException(
                    "Show not found with ID: " + showId
            );
        }

        return bookingRepository.findByShowId(showId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // =========================================================
    // CANCEL BOOKING
    // =========================================================

    @Transactional
    public BookingResponse cancelBooking(Long id) {

        Booking booking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found with ID: " + id
                                )
                        );


        // Check whether booking is already cancelled
        if (booking.getBookingStatus() ==
                BookingStatus.CANCELLED) {

            throw new RuntimeException(
                    "Booking is already cancelled"
            );
        }


        // Failed booking cannot be cancelled
        if (booking.getBookingStatus() ==
                BookingStatus.FAILED) {

            throw new RuntimeException(
                    "Failed booking cannot be cancelled"
            );
        }


        // Expired booking cannot be cancelled
        if (booking.getBookingStatus() ==
                BookingStatus.EXPIRED) {

            throw new RuntimeException(
                    "Expired booking cannot be cancelled"
            );
        }


        // Change booking status
        booking.setBookingStatus(
                BookingStatus.CANCELLED
        );


        // Release current seat reservations
        seatReservationRepository.deleteByBookingId(id);


        // Save cancelled booking
        Booking cancelledBooking =
                bookingRepository.save(booking);

        return mapToResponse(cancelledBooking);
    }


    // =========================================================
    // ENTITY → RESPONSE DTO
    // =========================================================

    private BookingResponse mapToResponse(
            Booking booking) {

        List<Long> seatIds =
                booking.getBookingSeats()
                        .stream()
                        .map(BookingSeat::getSeatId)
                        .toList();

        return new BookingResponse(
                booking.getId(),
                booking.getUserId(),
                booking.getShowId(),
                seatIds,
                booking.getTotalAmount(),
                booking.getBookingStatus(),
                booking.getBookingTime()
        );
    }
}

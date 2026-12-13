package com.kalagrid.booking.dto;

import com.kalagrid.booking.enums.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {
    private Long id;

    private Long userId;

    private Long showId;

    private List<Long> seatIds;

    private Double totalAmount;

    private BookingStatus bookingStatus;

    private LocalDateTime bookingTime;
}

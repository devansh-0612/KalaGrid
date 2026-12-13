package com.kalagrid.booking.dto;

import com.kalagrid.booking.enums.SeatType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SeatResponse {
    private Long id;
    private Long screenId;
    private String seatNumber;
    private SeatType seatType;
    private Boolean active;
}

package com.kalagrid.seat.dto;

import com.kalagrid.seat.enums.SeatType;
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
    private String row;
    private Integer col;
    private SeatType seatType;
    private Boolean active;
}

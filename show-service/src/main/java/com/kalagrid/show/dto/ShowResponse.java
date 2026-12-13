package com.kalagrid.show.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShowResponse {
    private Long id;

    private Long movieId;

    private Long screenId;

    private LocalDate showDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private String language;

    private Double price;

    private Boolean active;
}

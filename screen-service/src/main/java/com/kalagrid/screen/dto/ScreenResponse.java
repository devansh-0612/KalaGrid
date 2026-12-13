package com.kalagrid.screen.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ScreenResponse {
    private Long id;
    private String name;
    private Long theaterId;
    private String screenType;
    private Integer totalSeats;
    private Boolean active;
}

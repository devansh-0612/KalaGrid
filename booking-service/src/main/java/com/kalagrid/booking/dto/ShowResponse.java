package com.kalagrid.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShowResponse {
    private Long id;
    private Long screenId;
    private Double price;
    private Boolean active;
}

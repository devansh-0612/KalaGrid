package com.kalagrid.booking.client;

import com.kalagrid.booking.dto.SeatResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "SEAT-SERVICE")
public interface SeatClient {
    @GetMapping("/api/seats/{id}")
    SeatResponse getSeatById(
            @PathVariable("id") Long id
    );

    @GetMapping("/api/seats/screen/{screenId}")
    List<SeatResponse> getSeatsByScreen(
            @PathVariable("screenId") Long screenId
    );
}

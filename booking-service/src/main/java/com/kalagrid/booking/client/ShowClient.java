package com.kalagrid.booking.client;

import com.kalagrid.booking.dto.ShowResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "SHOW-SERVICE")
public interface ShowClient {
    @GetMapping("/api/shows/{id}")
    ShowResponse getShowById(
            @PathVariable("id") Long id
    );
}

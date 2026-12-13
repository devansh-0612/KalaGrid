package com.kalagrid.show.client;

import com.kalagrid.show.dto.ScreenResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "SCREEN-SERVICE")
public interface ScreenClient {
    @GetMapping("/api/screens/{id}")
    ScreenResponse getScreenById(@PathVariable("id") Long id);
}

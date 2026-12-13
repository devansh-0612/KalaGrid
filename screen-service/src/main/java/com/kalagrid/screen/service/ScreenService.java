package com.kalagrid.screen.service;

import com.kalagrid.screen.client.TheaterClient;
import com.kalagrid.screen.dto.ScreenRequest;
import com.kalagrid.screen.dto.ScreenResponse;
import com.kalagrid.screen.entity.Screen;
import com.kalagrid.screen.repository.ScreenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScreenService {
    private final ScreenRepository screenRepository;
    private final TheaterClient theaterClient;

    // Add Screen
    @Transactional
    public ScreenResponse addScreen(ScreenRequest request) {

        // Check whether theater exists
        theaterClient.getTheaterById(request.getTheaterId());

        Screen screen = Screen.builder()
                .name(request.getName())
                .theaterId(request.getTheaterId())
                .screenType(request.getScreenType())
                .totalSeats(request.getTotalSeats())
                .active(request.getActive() != null ? request.getActive() : true)
                .build();

        Screen savedScreen = screenRepository.save(screen);

        return mapToResponse(savedScreen);
    }

    // Get All Screens
    @Transactional(readOnly = true)
    public List<ScreenResponse> getAllScreens() {

        return screenRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Screen By ID
    @Transactional(readOnly = true)
    public ScreenResponse getScreenById(Long id) {

        Screen screen = screenRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Screen not found with ID: " + id
                        ));

        return mapToResponse(screen);
    }

    // Get Screens By Theater
    @Transactional(readOnly = true)
    public List<ScreenResponse> getScreensByTheater(Long theaterId) {

        // Check whether theater exists
        theaterClient.getTheaterById(theaterId);

        return screenRepository.findByTheaterId(theaterId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Active Screens
    @Transactional(readOnly = true)
    public List<ScreenResponse> getActiveScreens() {

        return screenRepository.findByActiveTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Active Screens By Theater
    @Transactional(readOnly = true)
    public List<ScreenResponse> getActiveScreensByTheater(Long theaterId) {

        // Check whether theater exists
        theaterClient.getTheaterById(theaterId);

        return screenRepository.findByTheaterIdAndActiveTrue(theaterId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Update Screen
    @Transactional
    public ScreenResponse updateScreen(Long id, ScreenRequest request) {

        Screen screen = screenRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Screen not found with ID: " + id
                        ));

        // Check whether new theater exists
        theaterClient.getTheaterById(request.getTheaterId());

        screen.setName(request.getName());
        screen.setTheaterId(request.getTheaterId());
        screen.setScreenType(request.getScreenType());
        screen.setTotalSeats(request.getTotalSeats());

        // Update active only when provided
        if (request.getActive() != null) {
            screen.setActive(request.getActive());
        }

        Screen updatedScreen = screenRepository.save(screen);

        return mapToResponse(updatedScreen);
    }

    // Delete Screen
    @Transactional
    public void deleteScreen(Long id) {

        Screen screen = screenRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Screen not found with ID: " + id
                        ));

        screenRepository.delete(screen);
    }

    // Entity → Response DTO
    private ScreenResponse mapToResponse(Screen screen) {

        return new ScreenResponse(
                screen.getId(),
                screen.getName(),
                screen.getTheaterId(),
                screen.getScreenType(),
                screen.getTotalSeats(),
                screen.getActive()
        );
    }
}

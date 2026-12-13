package com.kalagrid.theater.service;

import com.kalagrid.theater.client.CityClient;
import com.kalagrid.theater.dto.TheaterRequest;
import com.kalagrid.theater.dto.TheaterResponse;
import com.kalagrid.theater.entity.Theater;
import com.kalagrid.theater.repository.TheaterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TheaterService {

    private final TheaterRepository theaterRepository;
    private final CityClient cityClient;

    // Add Theater
    @Transactional
    public TheaterResponse addTheater(TheaterRequest request) {

        // Check whether city exists
        cityClient.getCityById(request.getCityId());

        Theater theater = Theater.builder()
                .name(request.getName())
                .address(request.getAddress())
                .cityId(request.getCityId())
                .totalScreens(request.getTotalScreens())
                .active(request.getActive() != null ? request.getActive() : true)
                .build();

        Theater savedTheater = theaterRepository.save(theater);

        return mapToResponse(savedTheater);
    }

    // Get All Theaters
    @Transactional(readOnly = true)
    public List<TheaterResponse> getAllTheaters() {

        return theaterRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Theater By ID
    @Transactional(readOnly = true)
    public TheaterResponse getTheaterById(Long id) {

        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Theater not found with ID: " + id
                        ));

        return mapToResponse(theater);
    }

    // Get Theaters By City
    @Transactional(readOnly = true)
    public List<TheaterResponse> getTheatersByCity(Long cityId) {

        // Check whether city exists
        cityClient.getCityById(cityId);

        return theaterRepository.findByCityId(cityId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Active Theaters
    @Transactional(readOnly = true)
    public List<TheaterResponse> getActiveTheaters() {

        return theaterRepository.findByActiveTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Active Theaters By City
    @Transactional(readOnly = true)
    public List<TheaterResponse> getActiveTheatersByCity(Long cityId) {

        // Check whether city exists
        cityClient.getCityById(cityId);

        return theaterRepository.findByCityIdAndActiveTrue(cityId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Update Theater
    @Transactional
    public TheaterResponse updateTheater(Long id, TheaterRequest request) {

        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Theater not found with ID: " + id
                        ));

        // Check whether new city exists
        cityClient.getCityById(request.getCityId());

        theater.setName(request.getName());
        theater.setAddress(request.getAddress());
        theater.setCityId(request.getCityId());
        theater.setTotalScreens(request.getTotalScreens());

        if (request.getActive() != null) {
            theater.setActive(request.getActive());
        }

        Theater updatedTheater = theaterRepository.save(theater);

        return mapToResponse(updatedTheater);
    }

    // Delete Theater
    @Transactional
    public void deleteTheater(Long id) {

        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Theater not found with ID: " + id
                        ));

        theaterRepository.delete(theater);
    }

    // Entity → Response DTO
    private TheaterResponse mapToResponse(Theater theater) {

        return new TheaterResponse(
                theater.getId(),
                theater.getName(),
                theater.getAddress(),
                theater.getCityId(),
                theater.getTotalScreens(),
                theater.getActive()
        );
    }
}

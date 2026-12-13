package com.kalagrid.show.service;

import com.kalagrid.show.client.MovieClient;
import com.kalagrid.show.client.ScreenClient;
import com.kalagrid.show.dto.ShowRequest;
import com.kalagrid.show.dto.ShowResponse;
import com.kalagrid.show.entity.Show;
import com.kalagrid.show.repository.ShowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieClient movieClient;
    private final ScreenClient screenClient;

    // Add Show
    @Transactional
    public ShowResponse addShow(ShowRequest request) {

        // Check whether movie exists
        movieClient.getMovieById(request.getMovieId());

        // Check whether screen exists
        screenClient.getScreenById(request.getScreenId());

        // Validate time
        validateShowTime(request.getStartTime(), request.getEndTime());

        // Check overlapping show
        checkShowOverlap(
                request.getScreenId(),
                request.getShowDate(),
                request.getStartTime(),
                request.getEndTime()
        );

        Show show = Show.builder()
                .movieId(request.getMovieId())
                .screenId(request.getScreenId())
                .showDate(request.getShowDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .language(request.getLanguage())
                .price(request.getPrice())
                .active(request.getActive() != null
                        ? request.getActive()
                        : true)
                .build();

        Show savedShow = showRepository.save(show);

        return mapToResponse(savedShow);
    }

    // Get All Shows
    @Transactional(readOnly = true)
    public List<ShowResponse> getAllShows() {

        return showRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Show By ID
    @Transactional(readOnly = true)
    public ShowResponse getShowById(Long id) {

        Show show = showRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Show not found with ID: " + id
                        ));

        return mapToResponse(show);
    }

    // Get Shows By Movie
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByMovie(Long movieId) {

        // Check whether movie exists
        movieClient.getMovieById(movieId);

        return showRepository.findByMovieId(movieId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Shows By Screen
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByScreen(Long screenId) {

        // Check whether screen exists
        screenClient.getScreenById(screenId);

        return showRepository.findByScreenId(screenId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Shows By Date
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByDate(
            java.time.LocalDate showDate) {

        return showRepository.findByShowDate(showDate)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Shows By Screen And Date
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByScreenAndDate(
            Long screenId,
            java.time.LocalDate showDate) {

        // Check whether screen exists
        screenClient.getScreenById(screenId);

        return showRepository.findByScreenIdAndShowDate(
                        screenId,
                        showDate
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Active Shows By Screen And Date
    @Transactional(readOnly = true)
    public List<ShowResponse> getActiveShowsByScreenAndDate(
            Long screenId,
            java.time.LocalDate showDate) {

        // Check whether screen exists
        screenClient.getScreenById(screenId);

        return showRepository.findByScreenIdAndShowDateAndActiveTrue(
                        screenId,
                        showDate
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Update Show
    @Transactional
    public ShowResponse updateShow(Long id, ShowRequest request) {

        Show show = showRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Show not found with ID: " + id
                        ));

        // Check whether movie exists
        movieClient.getMovieById(request.getMovieId());

        // Check whether screen exists
        screenClient.getScreenById(request.getScreenId());

        // Validate time
        validateShowTime(
                request.getStartTime(),
                request.getEndTime()
        );

        // Check overlapping show
        checkShowOverlapForUpdate(
                id,
                request.getScreenId(),
                request.getShowDate(),
                request.getStartTime(),
                request.getEndTime()
        );

        show.setMovieId(request.getMovieId());
        show.setScreenId(request.getScreenId());
        show.setShowDate(request.getShowDate());
        show.setStartTime(request.getStartTime());
        show.setEndTime(request.getEndTime());
        show.setLanguage(request.getLanguage());
        show.setPrice(request.getPrice());

        // Update active only when provided
        if (request.getActive() != null) {
            show.setActive(request.getActive());
        }

        Show updatedShow = showRepository.save(show);

        return mapToResponse(updatedShow);
    }

    // Delete Show
    @Transactional
    public void deleteShow(Long id) {

        Show show = showRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Show not found with ID: " + id
                        ));

        showRepository.delete(show);
    }

    // Validate Show Time
    private void validateShowTime(
            LocalTime startTime,
            LocalTime endTime) {

        if (startTime == null || endTime == null) {
            throw new RuntimeException(
                    "Start time and end time are required"
            );
        }

        if (!startTime.isBefore(endTime)) {
            throw new RuntimeException(
                    "Start time must be before end time"
            );
        }
    }

    // Check Overlapping Shows While Adding
    private void checkShowOverlap(
            Long screenId,
            java.time.LocalDate showDate,
            LocalTime startTime,
            LocalTime endTime) {

        List<Show> existingShows =
                showRepository.findByScreenIdAndShowDate(
                        screenId,
                        showDate
                );

        for (Show existingShow : existingShows) {

            if (isOverlapping(
                    startTime,
                    endTime,
                    existingShow.getStartTime(),
                    existingShow.getEndTime())) {

                throw new RuntimeException(
                        "Show overlaps with existing show ID: "
                                + existingShow.getId()
                );
            }
        }
    }

    // Check Overlapping Shows While Updating
    private void checkShowOverlapForUpdate(
            Long showId,
            Long screenId,
            java.time.LocalDate showDate,
            LocalTime startTime,
            LocalTime endTime) {

        List<Show> existingShows =
                showRepository.findByScreenIdAndShowDate(
                        screenId,
                        showDate
                );

        for (Show existingShow : existingShows) {

            // Ignore the show currently being updated
            if (existingShow.getId().equals(showId)) {
                continue;
            }

            if (isOverlapping(
                    startTime,
                    endTime,
                    existingShow.getStartTime(),
                    existingShow.getEndTime())) {

                throw new RuntimeException(
                        "Show overlaps with existing show ID: "
                                + existingShow.getId()
                );
            }
        }
    }

    // Overlap Logic
    private boolean isOverlapping(
            LocalTime newStart,
            LocalTime newEnd,
            LocalTime existingStart,
            LocalTime existingEnd) {

        return newStart.isBefore(existingEnd)
                && newEnd.isAfter(existingStart);
    }

    // Entity → Response DTO
    private ShowResponse mapToResponse(Show show) {

        return new ShowResponse(
                show.getId(),
                show.getMovieId(),
                show.getScreenId(),
                show.getShowDate(),
                show.getStartTime(),
                show.getEndTime(),
                show.getLanguage(),
                show.getPrice(),
                show.getActive()
        );
    }
}

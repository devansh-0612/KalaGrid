package com.kalagrid.show.repository;

import com.kalagrid.show.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {
    // Get shows by movie
    List<Show> findByMovieId(Long movieId);

    // Get shows by screen
    List<Show> findByScreenId(Long screenId);

    // Get shows by date
    List<Show> findByShowDate(LocalDate showDate);

    // Get shows by screen and date
    List<Show> findByScreenIdAndShowDate(
            Long screenId,
            LocalDate showDate
    );

    // Get active shows by screen and date
    List<Show> findByScreenIdAndShowDateAndActiveTrue(
            Long screenId,
            LocalDate showDate
    );
}

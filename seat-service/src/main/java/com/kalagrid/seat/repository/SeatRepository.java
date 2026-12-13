package com.kalagrid.seat.repository;

import com.kalagrid.seat.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByScreenId(Long screenId);

    List<Seat> findByScreenIdAndActiveTrue(Long screenId);

    boolean existsByScreenIdAndSeatNumber(
            Long screenId,
            String seatNumber
    );
}

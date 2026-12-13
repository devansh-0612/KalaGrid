package com.kalagrid.theater.repository;

import com.kalagrid.theater.entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TheaterRepository extends JpaRepository<Theater, Long> {
    List<Theater> findByCityId(Long cityId);

    List<Theater> findByActiveTrue();

    List<Theater> findByCityIdAndActiveTrue(Long cityId);
}

package com.ms.backend.repositories;

import com.ms.backend.entities.Screen;
import com.ms.backend.entities.ShowTime;
import com.ms.backend.entities.types.ShowTimeStatus;
import com.ms.backend.entities.types.TheaterStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface ShowTimeRepository extends JpaRepository<ShowTime, Long> {


    @Query("""
            SELECT S FROM ShowTime S
            WHERE S.startTime=:startTime
            AND S.startDate=:startDate
            AND S.screen=:screen
            AND status IN (:status)
            """)
    List<ShowTime> findByStartTimeAndStartDateAndScreenAndStatus(LocalTime startTime,
                                                  LocalDate startDate,
                                                  Screen screen,
                                                  List<ShowTimeStatus> status);
}

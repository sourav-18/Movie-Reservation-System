package com.ms.backend.repositories;

import com.ms.backend.dtos.DbInternal.MovieShowTimeDto;
import com.ms.backend.entities.Screen;
import com.ms.backend.entities.ShowTime;
import com.ms.backend.entities.types.ShowTimeStatus;
import com.ms.backend.entities.types.TheaterStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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

    @Query("""
            SELECT new com.ms.backend.dtos.DbInternal.MovieShowTimeDto
            (
            S.id showTimeId,
            S.startTime startTime,
            S.screen.id screenId,
            S.theater.id theaterId
            )
            FROM ShowTime S
            WHERE S.theater.id IN(:theaterIds)
            AND S.startDate=:showDate
            AND S.movie.id=:movieId
            """)
    List<MovieShowTimeDto> findMovieShowTime(
            @Param("theaterIds") List<Long> theaterIds,
            @Param("showDate") LocalDate showDate,
            @Param("movieId") Long movieId
    );
}

package com.ms.backend.repositories;

import com.ms.backend.dtos.DbInternal.TheaterBasicInfoDto;
import com.ms.backend.entities.City;
import com.ms.backend.entities.Theater;
import com.ms.backend.entities.types.TheaterStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface TheaterRepository extends JpaRepository<Theater, Long> {

    @Modifying
    @Query("""
            UPDATE Theater T SET T.status=:status WHERE T.id=:id
            """)
    Integer statusUpdate(
            @Param("id") Long theaterId,
            @Param("status") TheaterStatus status);

    @Query("""
            SELECT new com.ms.backend.dtos.DbInternal.TheaterBasicInfoDto(
            T.id id,
            T.name name
            )
            FROM Theater T INNER JOIN ShowTime S
            ON T.id=S.theater.id
            WHERE T.city.id=:cityId
            AND S.movie.id=:movieId
            AND S.startDate=:showDate
            GROUP BY T.id
            """)
    List<TheaterBasicInfoDto> findByMovieShowTime(
           @Param("cityId") Long cityId,
           @Param("movieId") Long movieId,
           @Param("showDate") LocalDate showDate,
           Pageable pageable
    );
}

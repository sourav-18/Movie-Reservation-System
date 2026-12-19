package com.ms.backend.repositories;

import com.ms.backend.dtos.DbInternal.RowColDbDto;
import com.ms.backend.dtos.response.SeatDto;
import com.ms.backend.entities.Screen;
import com.ms.backend.entities.Seat;
import com.ms.backend.entities.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    @Query("""
            SELECT s.rowNumber AS rowNumber,
                   s.columnNumber AS columnNumber
            FROM Seat s
            WHERE s.screen.id = :screenId
            """)
    List<RowColDbDto> getRowAndColumnByScreenId(
            @Param("screenId") Long screenId);

    @Query("""
            SELECT new com.ms.backend.dtos.response.SeatDto(
            s.id AS id,
            s.seatCategory.category AS seatCategory,
            s.status AS status,
            s.rowNumber AS rowNumber,
            s.columnNumber AS columnNumber,
            s.createdBy.email AS createdBy
            )
            FROM Seat s
            WHERE s.screen.id = :screenId
            AND s.theater.id = :theaterId
            """)
    List<SeatDto> findSeatByScreenId(
            @Param("screenId") Long screenId,
            @Param("theaterId") Long theaterId
    );

    Optional<Seat> findByIdAndScreenAndTheater(Long id, Screen screen, Theater theater);
}

package com.ms.backend.repositories;

import com.ms.backend.entities.BookSeat;
import com.ms.backend.entities.Seat;
import com.ms.backend.entities.ShowTime;
import com.ms.backend.entities.types.BookSeatStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookSeatRepository extends JpaRepository<BookSeat, Long> {

    Optional<BookSeat> findByShowTimeAndSeatAndStatusIn(
            ShowTime showTime,
            Seat seat,
            List<BookSeatStatus> statuses);

}

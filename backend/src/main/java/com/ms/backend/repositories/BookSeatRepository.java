package com.ms.backend.repositories;

import com.ms.backend.entities.BookSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookSeatRepository extends JpaRepository<BookSeat,Long> {

}

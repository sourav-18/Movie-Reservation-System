package com.ms.backend.exceptions;

import com.ms.backend.entities.types.BookSeatStatus;

public class SeatAlreadyBookException extends RuntimeException {
    public SeatAlreadyBookException(BookSeatStatus status) {
        super(status == BookSeatStatus.BOOKED ? "Seat already booked" : "Seat already in Reserved state");
    }
}

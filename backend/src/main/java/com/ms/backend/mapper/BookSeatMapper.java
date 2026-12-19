package com.ms.backend.mapper;


import com.ms.backend.dtos.request.BookSeatDto;
import com.ms.backend.entities.BookSeat;
import com.ms.backend.entities.Seat;
import com.ms.backend.entities.ShowTime;
import com.ms.backend.entities.User;
import com.ms.backend.entities.types.BookSeatStatus;

public class BookSeatMapper {
    public static BookSeat toEntity(User user, ShowTime showTime, Seat seat){
        return BookSeat.builder()
                .user(user)
                .showTime(showTime)
                .seat(seat)
                .status(BookSeatStatus.RESERVED)
                .build();
    }
}

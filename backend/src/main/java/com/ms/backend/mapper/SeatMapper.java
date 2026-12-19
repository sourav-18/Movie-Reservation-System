package com.ms.backend.mapper;

import com.ms.backend.dtos.request.SeatCreateDto;
import com.ms.backend.dtos.response.SeatDto;
import com.ms.backend.dtos.response.SeatListDto;
import com.ms.backend.entities.*;
import com.ms.backend.entities.types.SeatStatus;

import java.util.List;

public class SeatMapper {
    public static Seat toEntity(SeatCreateDto dto, ScreenSeatCategory category, Screen screen, Theater theater, TheaterAdmin theaterAdmin) {
        return Seat.builder()
                .seatCategory(category)
                .rowNumber(dto.getRowNumber())
                .columnNumber(dto.getColumnNumber())
                .screen(screen)
                .status(SeatStatus.ACTIVE)
                .theater(theater)
                .createdBy(theaterAdmin)
                .build();
    }

    public static SeatDto toDto(Seat entity) {
        return SeatDto.builder().id(entity.getId())
                .seatCategory(entity.getSeatCategory().getCategory())
                .rowNumber(entity.getColumnNumber())
                .columnNumber(entity.getColumnNumber())
                .status(entity.getStatus())
                .createdBy(entity.getCreatedBy().getEmail())
                .build();
    }

    public static SeatListDto toDto(List<SeatDto> seats,Screen screen,Theater theater) {
        return SeatListDto.builder()
                .seats(seats)
                .screeId(screen.getId())
                .theaterId(theater.getId())
                .build();
    }

}

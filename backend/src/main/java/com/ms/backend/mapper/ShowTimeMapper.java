package com.ms.backend.mapper;

import com.ms.backend.dtos.request.ShowTimeCreateDto;
import com.ms.backend.dtos.response.ShowTimeDto;
import com.ms.backend.entities.Movie;
import com.ms.backend.entities.Screen;
import com.ms.backend.entities.ShowTime;
import com.ms.backend.entities.Theater;
import com.ms.backend.entities.types.ShowTimeStatus;

public class ShowTimeMapper {
    public static ShowTime toEntity(ShowTimeCreateDto body, Movie movie, Theater theater, Screen screen) {
        return ShowTime.builder()
                .movie(movie)
                .theater(theater)
                .screen(screen)
                .startDate(body.getStartDate())
                .startTime(body.getStartTime())
                .status(ShowTimeStatus.ACTIVE)
                .build();
    }

    public static ShowTimeDto toDto(ShowTime showTime) {
        return ShowTimeDto.builder()
                .id(showTime.getId())
                .theaterId(showTime.getTheater().getId())
                .movieId(showTime.getMovie().getId())
                .screenId(showTime.getScreen().getId())
                .startTime(showTime.getStartTime())
                .startDate(showTime.getStartDate())
                .status(showTime.getStatus())
                .build();
    }
}

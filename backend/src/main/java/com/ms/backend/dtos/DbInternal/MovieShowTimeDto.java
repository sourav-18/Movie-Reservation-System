package com.ms.backend.dtos.DbInternal;

import lombok.Getter;

import java.time.LocalTime;

@Getter
public class MovieShowTimeDto {
    private Long showTimeId;
    private LocalTime startTime;
    private Long screenId;
    private Long theaterId;

    public MovieShowTimeDto(Long showTimeId, LocalTime startTime, Long screenId, Long theaterId) {
        this.showTimeId = showTimeId;
        this.startTime = startTime;
        this.screenId = screenId;
        this.theaterId = theaterId;
    }
}

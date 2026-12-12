package com.ms.backend.dtos.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class ShowTimeCreateDto {

    @NotNull
    @Positive
    private Long screenId;

    @NotNull
    @Positive
    private Long movieId;

    @NotNull
    private LocalTime startTime;

    @NotNull
    private LocalDate startDate;
}

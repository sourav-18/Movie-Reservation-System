package com.ms.backend.dtos.response;

import com.ms.backend.entities.types.ShowTimeStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShowTimeDto {
    private Long id;
    private Long theaterId;
    private Long movieId;
    private Long screenId;
    private LocalTime startTime;
    private LocalDate startDate;
    private ShowTimeStatus status;
}

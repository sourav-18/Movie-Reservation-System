package com.ms.backend.dtos.request;

import com.ms.backend.entities.types.ScreenStatus;
import com.ms.backend.entities.types.SeatStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SeatStatusUpdateDto {
    @NotNull
    @Positive
    private Long id;

    @NotNull
    @Positive
    private Long screenId;

    @NotNull
    private SeatStatus status;

}

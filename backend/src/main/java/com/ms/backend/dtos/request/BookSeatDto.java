package com.ms.backend.dtos.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookSeatDto {
    @NotNull
    @Min(1)
    @Positive
    private Long showTimeId;

    @NotNull
    @Min(1)
    @Positive
    private Long seatId;
}

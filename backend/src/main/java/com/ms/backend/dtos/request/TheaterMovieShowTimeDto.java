package com.ms.backend.dtos.request;

import com.ms.backend.data.ConstantData;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class TheaterMovieShowTimeDto {

    @NotNull
    private LocalDate showDate;

    @NotNull
    @Positive
    @Min(1)
    private Long movieId;

    @Min(ConstantData.PAGINATION_DEFAULT_PAGE)
    @Positive
    private Integer page = ConstantData.PAGINATION_DEFAULT_PAGE;

    @Min(ConstantData.PAGINATION_DEFAULT_MINIMUM_PAGE_SIZE_LIMIT)
    @Max(ConstantData.PAGINATION_DEFAULT_MAXIMUM_PAGE_SIZE_LIMIT)
    @Positive
    private Integer limit = ConstantData.PAGINATION_DEFAULT_PAGE_SIZE;
}

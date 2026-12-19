package com.ms.backend.dtos.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ScreenCategoryCreateDto {
    @NotNull
    @Positive
    @Min(1)
    private Long screenId;

    @NotBlank
    private String category;
}

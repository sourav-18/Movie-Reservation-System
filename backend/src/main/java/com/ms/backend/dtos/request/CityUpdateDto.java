package com.ms.backend.dtos.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CityUpdateDto {
    @NotNull
    private Long cityId;
}

package com.ms.backend.dtos.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class ScreenSeatCategoryDto {
    private Long id;
    private String category;
    private Long screenId;
    private Long createdBy;
    private LocalDateTime createdAt;
}

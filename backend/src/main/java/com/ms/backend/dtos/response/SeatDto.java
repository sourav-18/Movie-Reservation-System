package com.ms.backend.dtos.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.ms.backend.entities.types.SeatStatus;
import com.ms.backend.entities.types.SeatTypes;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SeatDto {
    private long id;
    private String seatCategory;
    private SeatStatus status;
    private int rowNumber;
    private int columnNumber;
    private String createdBy;
}

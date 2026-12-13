package com.ms.backend.dtos.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ms.backend.dtos.DbInternal.MovieShowTimeDto;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class TheaterMovieShowTimeResDto {
    private Long theaterId;
    private String theaterName;

    @JsonIgnoreProperties({"theaterId"})
    private List<MovieShowTimeDto> times;
}

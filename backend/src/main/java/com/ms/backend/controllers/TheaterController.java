package com.ms.backend.controllers;

import com.ms.backend.dtos.request.TheaterMovieShowTimeDto;
import com.ms.backend.dtos.response.ApiResponseDto;
import com.ms.backend.dtos.response.TheaterDto;
import com.ms.backend.dtos.response.TheaterMovieShowTimeResDto;
import com.ms.backend.services.TheaterService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/v1/theaters")
@RequiredArgsConstructor
public class TheaterController {

    private final TheaterService theaterService;

    @GetMapping("/movie-show-time")
    public ResponseEntity<ApiResponseDto<List<TheaterMovieShowTimeResDto> >> getTheaterByMovieShowTime(
            HttpServletRequest request,
            @Valid @ModelAttribute TheaterMovieShowTimeDto params
    ) {

        Long cityId = (Long) request.getAttribute("city-id");
        List<TheaterMovieShowTimeResDto> dtos = theaterService.getTheaterByMovieShowTime(params, cityId);
        ApiResponseDto<List<TheaterMovieShowTimeResDto>> apiResponse =
                new ApiResponseDto<>(200, "Theater List fetch successfully", dtos);
        return ResponseEntity.status(200).body(apiResponse);
    }

}

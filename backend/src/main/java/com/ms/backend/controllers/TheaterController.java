package com.ms.backend.controllers;

import com.ms.backend.dtos.request.TheaterMovieShowTimeDto;
import com.ms.backend.services.TheaterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/theaters")
@RequiredArgsConstructor
public class TheaterController {

    private final TheaterService theaterService;

    @GetMapping("/movie-show-time")
    public Object getTheaterByMovieShowTime(
            @Valid @ModelAttribute TheaterMovieShowTimeDto params
            ){
       return theaterService.getTheaterByMovieShowTime(params,2L);
    }

}

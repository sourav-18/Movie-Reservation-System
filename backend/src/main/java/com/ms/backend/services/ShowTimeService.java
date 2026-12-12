package com.ms.backend.services;

import com.ms.backend.dtos.request.ShowTimeCreateDto;
import com.ms.backend.dtos.response.ShowTimeDto;
import com.ms.backend.entities.Movie;
import com.ms.backend.entities.Screen;
import com.ms.backend.entities.ShowTime;
import com.ms.backend.entities.Theater;
import com.ms.backend.entities.types.MovieStatus;
import com.ms.backend.entities.types.ShowTimeStatus;
import com.ms.backend.exceptions.DataNotFoundException;
import com.ms.backend.exceptions.ShowTimeAlreadyExist;
import com.ms.backend.mapper.ShowTimeMapper;
import com.ms.backend.repositories.MovieRepository;
import com.ms.backend.repositories.ScreenRepository;
import com.ms.backend.repositories.ShowTimeRepository;
import com.ms.backend.repositories.TheaterRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowTimeService {

    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;
    private final TheaterRepository theaterRepository;
    private final ShowTimeRepository showTimeRepository;

    public ShowTimeDto create(ShowTimeCreateDto body, Long theaterId) {
        Movie movie = movieRepository.findByIdAndStatus(body.getMovieId(), MovieStatus.ACTIVE)
                .orElseThrow(() -> new DataNotFoundException("Movie not found"));

        Theater theaterReference = theaterRepository.getReferenceById(theaterId);
        Screen screen = screenRepository.findByIdAndTheater(body.getScreenId(), theaterReference)
                .orElseThrow(() -> new DataNotFoundException("Screen not found"));

        List<ShowTime> existShowTime = showTimeRepository.findByStartTimeAndStartDateAndScreenAndStatus(body.getStartTime(),
                body.getStartDate(),
                screen,
                List.of(ShowTimeStatus.ACTIVE, ShowTimeStatus.INACTIVE));

        if (!existShowTime.isEmpty()) {
            throw new ShowTimeAlreadyExist(body.getStartTime(), body.getStartDate());
        }
        ShowTime showTime = ShowTimeMapper.toEntity(body, movie, theaterReference, screen);
        showTimeRepository.save(showTime);
        return ShowTimeMapper.toDto(showTime);
    }
}

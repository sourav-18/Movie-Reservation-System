package com.ms.backend.services;

import com.ms.backend.dtos.request.ShowTimeCreateDto;
import com.ms.backend.entities.ShowTime;
import com.ms.backend.entities.Theater;
import com.ms.backend.entities.types.MovieStatus;
import com.ms.backend.entities.types.ShowTimeStatus;
import com.ms.backend.exceptions.DataNotFoundException;
import com.ms.backend.exceptions.ShowTimeAlreadyExist;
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

    private Object create(ShowTimeCreateDto body, Long theaterId) {
        movieRepository.findByIdAndStatus(body.getMovieId(), MovieStatus.ACTIVE)
                .orElseThrow(() -> new DataNotFoundException("Movie not found"));

        Theater theaterReference = theaterRepository.getReferenceById(theaterId);
        screenRepository.findByIdAndTheater(body.getScreenId(), theaterReference)
                .orElseThrow(() -> new DataNotFoundException("Screen not found"));

        List<ShowTime> existShowTime = showTimeRepository.findByStartTimeAndStartDateAndStatus(body.getStartTime(),
                body.getStartDate(),
                List.of(ShowTimeStatus.ACTIVE, ShowTimeStatus.INACTIVE));

        if (!existShowTime.isEmpty()) {
            throw new ShowTimeAlreadyExist(body.getStartTime(), body.getStartDate());
        }
        return;
    }
}

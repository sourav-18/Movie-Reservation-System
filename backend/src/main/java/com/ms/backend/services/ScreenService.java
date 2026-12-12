package com.ms.backend.services;

import com.ms.backend.dtos.request.ScreenCreateDto;
import com.ms.backend.dtos.request.ScreenStatusUpdateDto;
import com.ms.backend.dtos.request.ScreenUpdateDto;
import com.ms.backend.dtos.response.ScreenDto;
import com.ms.backend.entities.Screen;
import com.ms.backend.entities.Theater;
import com.ms.backend.entities.TheaterAdmin;
import com.ms.backend.exceptions.DataNotFoundException;
import com.ms.backend.exceptions.ScreenNameAlreadyExist;
import com.ms.backend.mapper.ScreenMapper;
import com.ms.backend.repositories.ScreenRepository;
import com.ms.backend.repositories.TheaterAdminRepository;
import com.ms.backend.repositories.TheaterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ScreenService {

    private final TheaterRepository theaterRepository;
    private final ScreenRepository screenRepository;
    private final TheaterAdminRepository theaterAdminRepository;


    public ScreenDto createScreen(ScreenCreateDto body, Long theaterId, Long theaterAdminId) {
        Theater theater = theaterRepository.getReferenceById(theaterId);
        Screen existScreen = screenRepository.findByNameAndTheater(body.getName(), theater).orElse(null);
        if (existScreen != null) {
            throw new ScreenNameAlreadyExist(body.getName() + " already exist");
        }
        TheaterAdmin theaterAdminReference = theaterAdminRepository.getReferenceById(theaterAdminId);
        Screen newScreen = ScreenMapper.toEntity(body, theater, theaterAdminReference);
        screenRepository.save(newScreen);

        return ScreenMapper.toDto(newScreen);
    }

    public List<ScreenDto> getScreenByTheater(Long theaterId) {
        Theater theater = theaterRepository.getReferenceById(theaterId);
        List<Screen> screens = screenRepository.findByTheater(theater);
        if (screens.isEmpty()) {
            throw new DataNotFoundException("Screen not found");
        }
        return screens.stream().map(ScreenMapper::toDto).toList();
    }

    @Transactional
    public ScreenDto update(ScreenUpdateDto body, Long theaterId) {
        Screen screen = screenRepository.findByIdAndTheater(body.getId(),
                        theaterRepository.getReferenceById(theaterId))
                .orElseThrow(() -> new DataNotFoundException("Screen not found"));

        Theater theater = theaterRepository.getReferenceById(theaterId);
        Screen isNameExist = screenRepository.findByNameAndTheater(body.getName(), theater).orElse(null);
        if (isNameExist != null && !Objects.equals(isNameExist.getId(), body.getId())) {
            throw new ScreenNameAlreadyExist(body.getName() + " already exist");
        }
        screen.setName(body.getName());
        return ScreenMapper.toDto(screen);
    }

    @Transactional
    public void statusUpdate(ScreenStatusUpdateDto body, Long theaterId) {

        Screen screen = screenRepository.findByIdAndTheater(body.getId(),
                        theaterRepository.getReferenceById(theaterId))
                .orElseThrow(() -> new DataNotFoundException("Screen not found"));
        screen.setStatus(body.getStatus());
    }
}

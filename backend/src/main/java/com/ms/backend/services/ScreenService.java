package com.ms.backend.services;

import com.ms.backend.dtos.request.ScreenCategoryCreateDto;
import com.ms.backend.dtos.request.ScreenCreateDto;
import com.ms.backend.dtos.request.ScreenStatusUpdateDto;
import com.ms.backend.dtos.request.ScreenUpdateDto;
import com.ms.backend.dtos.response.ScreenDto;
import com.ms.backend.dtos.response.ScreenSeatCategoryDto;
import com.ms.backend.entities.Screen;
import com.ms.backend.entities.ScreenSeatCategory;
import com.ms.backend.entities.Theater;
import com.ms.backend.entities.TheaterAdmin;
import com.ms.backend.exceptions.AlreadyExistException;
import com.ms.backend.exceptions.DataNotFoundException;
import com.ms.backend.exceptions.ScreenNameAlreadyExist;
import com.ms.backend.mapper.ScreenMapper;
import com.ms.backend.mapper.ScreenSeatCategoryMapper;
import com.ms.backend.repositories.ScreenRepository;
import com.ms.backend.repositories.ScreenSeatCategoryRepository;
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
    private final ScreenSeatCategoryRepository screenSeatCategoryRepository;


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

    public ScreenSeatCategoryDto addCategory(ScreenCategoryCreateDto body, Long theaterId, Long theaterAdminId) {
        Theater theaterReference = theaterRepository.getReferenceById(theaterId);
        TheaterAdmin theaterAdminReference = theaterAdminRepository.getReferenceById(theaterAdminId);
        Screen screen = screenRepository.findByIdAndTheater(body.getScreenId(), theaterReference)
                .orElseThrow(() -> new DataNotFoundException("Screen not found"));
        ScreenSeatCategory isAlreadyExist = screenSeatCategoryRepository
                .findByScreenAndCategory(screen, body.getCategory()).orElse(null);

        if (isAlreadyExist != null) {
            throw new AlreadyExistException("Screen seat category already exist");
        }
        ScreenSeatCategory entity = ScreenSeatCategoryMapper.toEntity(screen, theaterAdminReference, body.getCategory());
        screenSeatCategoryRepository.save(entity);
        return ScreenSeatCategoryMapper.toDto(entity);
    }

    public List<ScreenSeatCategoryDto>screenSeatCategoryList(Long screenId,Long theaterId){
        Theater theaterReference = theaterRepository.getReferenceById(theaterId);
        Screen screen = screenRepository.findByIdAndTheater(screenId, theaterReference)
                .orElseThrow(() -> new DataNotFoundException("Screen not found"));
        List<ScreenSeatCategory> entities = screenSeatCategoryRepository.findByScreen(screen);
        if(entities.isEmpty()){
            throw new DataNotFoundException("Screen Seat Category not found");
        }
        return entities.stream().map(ScreenSeatCategoryMapper::toDto).toList();
    }
}

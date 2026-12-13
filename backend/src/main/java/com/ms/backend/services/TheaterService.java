package com.ms.backend.services;

import com.ms.backend.dtos.DbInternal.MovieShowTimeDto;
import com.ms.backend.dtos.DbInternal.TheaterBasicInfoDto;
import com.ms.backend.dtos.request.*;
import com.ms.backend.dtos.response.TheaterDto;
import com.ms.backend.dtos.response.TheaterMovieShowTimeResDto;
import com.ms.backend.entities.City;
import com.ms.backend.entities.Theater;
import com.ms.backend.entities.TheaterAdmin;
import com.ms.backend.entities.types.TheaterStatus;
import com.ms.backend.exceptions.DataNotFoundException;
import com.ms.backend.exceptions.EmailAlreadyExistException;
import com.ms.backend.mapper.TheaterAdminMapper;
import com.ms.backend.mapper.TheaterMapper;
import com.ms.backend.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TheaterService {

    private final CityRepository cityRepository;
    private final AdminRepository adminRepository;
    private final TheaterRepository theaterRepository;
    private final TheaterAdminRepository theaterAdminRepository;
    private final ShowTimeRepository showTimeRepository;

    private final TheaterAdminService theaterAdminService;

    private final TheaterAdminMapper theaterAdminMapper;

    @Transactional
    public TheaterDto create(TheaterCreateDto body, Long adminId) {
        TheaterAdmin isEmailAlreadyExist = theaterAdminRepository.findByEmail(body.getEmail()).orElse(null);

        if (isEmailAlreadyExist != null) {
            throw new EmailAlreadyExistException("Email already exists");
        }
        City city = cityRepository.findById(body.getCityId())
                .orElseThrow(() -> new DataNotFoundException("City id not found"));

        Theater newTheater = TheaterMapper.toEntity(body, city, adminRepository.getReferenceById(adminId));
        theaterRepository.save(newTheater);
        TheaterAdminCreateDto theaterAdminDto = theaterAdminMapper.toDto(body);
        theaterAdminService.create(theaterAdminDto, newTheater);
        //todo sent password in main
        return TheaterMapper.toDto(newTheater);
    }

    public TheaterDto getMyTheaterDetails(Long theaterAdminId) {
        TheaterAdmin theaterAdmin = theaterAdminRepository.findById(theaterAdminId)
                .orElseThrow(() -> new DataNotFoundException("Theater admin not found"));
        TheaterDto dto = TheaterMapper.toDto(theaterAdmin.getTheater());
        dto.setCreatedBy(null);
        return dto;
    }

    public List<TheaterDto> getTheaters(PageLimitSortDto params) {
        Pageable pageable = PageRequest.of(params.getPage() - 1,
                params.getLimit(),
                params.getSort() == 1 ? Sort.by("id").ascending() : Sort.by("id").descending()
        );

        Page<Theater> theaters = theaterRepository.findAll(pageable);
        if (theaters.isEmpty()) {
            throw new DataNotFoundException("Theater not found");
        }
        String ans = "dddf";
        char[] charArray = ans.toCharArray();
        Arrays.sort(charArray);
        return theaters.get().map(TheaterMapper::toDto).toList();
    }

    public TheaterDto getDetailsById(Long id) {
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Theater  not found"));
        return TheaterMapper.toDto(theater);
    }

    @Transactional
    public void statusUpdate(TheaterStatusUpdateDto body) {
        Integer isUpdate = theaterRepository.statusUpdate(body.getId(), body.getStatus());
        if (isUpdate == 0) {
            throw new DataNotFoundException("Theater not found");
        }
    }

    @Transactional
    public TheaterDto update(TheaterUpdateDto body) {
        Theater theater = theaterRepository.findById(body.getId())
                .orElseThrow(() -> new DataNotFoundException("Theater not found"));

        City city = cityRepository.findById(body.getCityId())
                .orElseThrow(() -> new DataNotFoundException("City id not found"));

        theater.setName(body.getName());
        theater.setCity(city);
        return TheaterMapper.toDto(theater);
    }

    private boolean isActive(Long theaterId) {
        Theater theater = theaterRepository.findById(theaterId).orElse(null);
        if (theater == null || theater.getStatus() == TheaterStatus.INACTIVE) return false;
        return true;
    }

    public List<TheaterMovieShowTimeResDto> getTheaterByMovieShowTime(TheaterMovieShowTimeDto params, Long cityId) {
        Pageable pageable = PageRequest.of(params.getPage() - 1,
                params.getLimit(),
                Sort.by("T.id").ascending()
        );
        List<TheaterBasicInfoDto> theaterBasicInfos = theaterRepository.findByMovieShowTime(cityId,
                params.getMovieId(),
                params.getShowDate(), pageable);

        if (theaterBasicInfos.isEmpty()) {
            throw new DataNotFoundException("Theater not found");
        }

        List<Long> theaterIds = theaterBasicInfos.stream().map(TheaterBasicInfoDto::getId).toList();

        List<MovieShowTimeDto> movieShowTime = showTimeRepository.findMovieShowTime(theaterIds, params.getShowDate(), params.getMovieId());
        Map<Long, List<MovieShowTimeDto>> showTimeMap = movieShowTime.stream().collect(Collectors.groupingBy(
                MovieShowTimeDto::getTheaterId,
                Collectors.mapping((item) -> item, Collectors.toList())
        ));

        return theaterBasicInfos.stream().map((item) -> {
            return TheaterMovieShowTimeResDto.builder()
                    .theaterId(item.getId())
                    .theaterName(item.getName())
                    .times(showTimeMap.get(item.getId()))
                    .build();
        }).toList();
    }


}

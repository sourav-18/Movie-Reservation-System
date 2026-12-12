package com.ms.backend.services;

import com.ms.backend.dtos.DbInternal.RowColDbDto;
import com.ms.backend.dtos.request.SeatListCreateDto;
import com.ms.backend.dtos.request.SeatStatusUpdateDto;
import com.ms.backend.dtos.response.SeatDto;
import com.ms.backend.dtos.response.SeatListDto;
import com.ms.backend.entities.Screen;
import com.ms.backend.entities.Seat;
import com.ms.backend.entities.Theater;
import com.ms.backend.entities.TheaterAdmin;
import com.ms.backend.exceptions.DataNotFoundException;
import com.ms.backend.exceptions.SeatAlreadyExistsException;
import com.ms.backend.mapper.SeatMapper;
import com.ms.backend.repositories.ScreenRepository;
import com.ms.backend.repositories.SeatRepository;
import com.ms.backend.repositories.TheaterAdminRepository;
import com.ms.backend.repositories.TheaterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final TheaterRepository theaterRepository;
    private final ScreenRepository screenRepository;
    private final SeatRepository seatRepository;
    private final TheaterAdminRepository theaterAdminRepository;

    public SeatListDto create(SeatListCreateDto body, Long theaterId, Long theaterAdminId) {
        Theater theater = theaterRepository.getReferenceById(theaterId);

        Screen screen = screenRepository.findByIdAndTheater(body.getScreenId(), theater)
                .orElseThrow(() -> new DataNotFoundException("Screen id not found"));

        List<RowColDbDto> rowCols = seatRepository.getRowAndColumnByScreenId(body.getScreenId());

        Set<String> existingSeats = rowCols.stream()
                .map(item -> item.getRowNumber() + "-" + item.getColumnNumber())
                .collect(Collectors.toSet());

        body.getSeats().forEach(inputSeat -> {
            String key = inputSeat.getRowNumber() + "-" + inputSeat.getColumnNumber();

            if (existingSeats.contains(key)) {
                throw new SeatAlreadyExistsException(inputSeat.getRowNumber(), inputSeat.getColumnNumber());
            }
        });

        TheaterAdmin theaterAdminReference = theaterAdminRepository.getReferenceById(theaterAdminId);

        List<Seat> newSeats = body.getSeats().stream().map((item) -> SeatMapper
                .toEntity(item, screen, theater, theaterAdminReference)).toList();
        seatRepository.saveAll(newSeats);

        List<SeatDto> seatDtos = newSeats.stream().map((item) -> {
            SeatDto dto = SeatMapper.toDto(item);
            dto.setCreatedBy(null);
            return dto;
        }).toList();

        return SeatMapper.toDto(seatDtos, screen, theater);
    }

    public List<SeatDto> getSeatByScreen(Long theaterId, Long screenId) {
        List<SeatDto> seatDtos = seatRepository.findSeatByScreenId(screenId, theaterId);
        if (seatDtos.isEmpty()) {
            throw new DataNotFoundException("seat are not present in this theater");
        }
        return seatDtos;
    }

    @Transactional
    public void statusUpdate(SeatStatusUpdateDto body, Long theaterId) {
        Seat seat = seatRepository.findByIdAndScreenAndTheater(body.getId(),
                        screenRepository.getReferenceById(body.getScreenId()),
                        theaterRepository.getReferenceById(theaterId))
                .orElseThrow(() -> new DataNotFoundException("seat not found"));
        seat.setStatus(body.getStatus());

    }

}

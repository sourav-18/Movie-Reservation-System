package com.ms.backend.services;

import com.ms.backend.dtos.DbInternal.RowColDbDto;
import com.ms.backend.dtos.request.BookSeatDto;
import com.ms.backend.dtos.request.SeatCreateDto;
import com.ms.backend.dtos.request.SeatListCreateDto;
import com.ms.backend.dtos.request.SeatStatusUpdateDto;
import com.ms.backend.dtos.response.SeatDto;
import com.ms.backend.dtos.response.SeatListDto;
import com.ms.backend.entities.*;
import com.ms.backend.entities.types.BookSeatStatus;
import com.ms.backend.entities.types.ShowTimeStatus;
import com.ms.backend.exceptions.DataNotFoundException;
import com.ms.backend.exceptions.InActiveStatusException;
import com.ms.backend.exceptions.SeatAlreadyBookException;
import com.ms.backend.exceptions.SeatAlreadyExistsException;
import com.ms.backend.mapper.BookSeatMapper;
import com.ms.backend.mapper.SeatMapper;
import com.ms.backend.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final TheaterRepository theaterRepository;
    private final ScreenRepository screenRepository;
    private final SeatRepository seatRepository;
    private final TheaterAdminRepository theaterAdminRepository;
    private final ShowTimeRepository showTimeRepository;
    private final BookSeatRepository bookSeatRepository;
    private final UserRepository userRepository;
    private final ScreenSeatCategoryRepository screenSeatCategoryRepository;

    public SeatListDto create(SeatListCreateDto body, Long theaterId, Long theaterAdminId) {
        Theater theater = theaterRepository.getReferenceById(theaterId);

        Screen screen = screenRepository.findByIdAndTheater(body.getScreenId(), theater)
                .orElseThrow(() -> new DataNotFoundException("Screen id not found"));

        Set<Long> seatCategoryIds = body.getSeats().stream()
                .map(SeatCreateDto::getCategoryId)
                .collect(Collectors.toSet());

        Integer seatCategoryCount = screenSeatCategoryRepository.matchingCategoryCount(screen, seatCategoryIds);

        if (seatCategoryCount != seatCategoryIds.size()) {
            throw new DataNotFoundException("seat CategoryId not found");
        }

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
                .toEntity(item,
                        screenSeatCategoryRepository.getReferenceById(item.getCategoryId()),
                        screen, theater, theaterAdminReference)).toList();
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

    public Object bookSeat(BookSeatDto body, Long userId) {
        ShowTime showTime = showTimeRepository.findById(body.getShowTimeId())
                .orElseThrow(() -> new DataNotFoundException("ShowTime not found"));
        if (showTime.getStatus() != ShowTimeStatus.ACTIVE) {
            throw new InActiveStatusException("ShowTime is not Active", HttpStatus.BAD_REQUEST);
        }
        Seat seat = seatRepository.findById(body.getSeatId())
                .orElseThrow(() -> new DataNotFoundException("Seat not found"));

        if (!Objects.equals(seat.getScreen().getId(), showTime.getScreen().getId())) {
            throw new DataNotFoundException("Seat not found for this ShowTime");
        }
        //todo payment
        BookSeat isAlreadyBookSeat = bookSeatRepository.findByShowTimeAndSeatAndStatusIn(showTime, seat,
                List.of(BookSeatStatus.BOOKED, BookSeatStatus.RESERVED)).orElse(null);
        if (isAlreadyBookSeat != null) {
            throw new SeatAlreadyBookException(isAlreadyBookSeat.getStatus());
        }
        User userReference = userRepository.getReferenceById(userId);
        BookSeat bookSeatEntity = BookSeatMapper.toEntity(userReference, showTime, seat);
        bookSeatRepository.save(bookSeatEntity);
        return bookSeatEntity.getId();
    }

}

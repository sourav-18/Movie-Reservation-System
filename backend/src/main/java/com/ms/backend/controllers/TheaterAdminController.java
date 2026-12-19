package com.ms.backend.controllers;

import com.ms.backend.dtos.request.*;
import com.ms.backend.dtos.response.*;
import com.ms.backend.entities.Screen;
import com.ms.backend.services.ScreenService;
import com.ms.backend.services.SeatService;
import com.ms.backend.services.ShowTimeService;
import com.ms.backend.services.TheaterService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/theater-admins")
@RequiredArgsConstructor
@PreAuthorize("hasRole('theater-admin')")
public class TheaterAdminController {

    private final TheaterService theaterService;
    private final ScreenService screenService;
    private final SeatService seatService;
    private final ShowTimeService showTimeService;

    @GetMapping("/my-theater")
    public ResponseEntity<ApiResponseDto<TheaterDto>> getMyTheaterDetails(HttpServletRequest request) {
        Long theaterAdminId = (Long) request.getAttribute("auth-id");
        TheaterDto theaterDto = theaterService.getMyTheaterDetails(theaterAdminId);
        ApiResponseDto<TheaterDto> apiResponse =
                new ApiResponseDto<>(200, "Theater details fetch successfully", theaterDto);
        return ResponseEntity.status(200).body(apiResponse);
    }

    @PostMapping("/theater/screen")
    public ResponseEntity<ApiResponseDto<ScreenDto>> screenCreate(HttpServletRequest request, @Valid @RequestBody ScreenCreateDto body) {
        Long theaterAdminId = (Long) request.getAttribute("auth-id");
        Long theaterId = (Long) request.getAttribute("theater-id");
        ScreenDto screenDto = screenService.createScreen(body, theaterId, theaterAdminId);
        ApiResponseDto<ScreenDto> apiResponse =
                new ApiResponseDto<>(201, "Screen create successfully", screenDto);
        return ResponseEntity.status(201).body(apiResponse);
    }

    @GetMapping("/theater/screen")
    public ResponseEntity<ApiResponseDto<List<ScreenDto>>> getMyTheaterScreenDetails(
            HttpServletRequest request
    ) {
        Long theaterId = (Long) request.getAttribute("theater-id");
        List<ScreenDto> screens = screenService.getScreenByTheater(theaterId);
        ApiResponseDto<List<ScreenDto>> apiResponse =
                new ApiResponseDto<>(200, "Theater screen fetch successfully", screens);
        return ResponseEntity.status(200).body(apiResponse);
    }

    @PutMapping("/theater/screen")
    public ResponseEntity<ApiResponseDto<ScreenDto>> screenUpdate(
            HttpServletRequest request,
            @Valid @RequestBody ScreenUpdateDto body
    ) {
        Long theaterId = (Long) request.getAttribute("theater-id");
        ScreenDto screen = screenService.update(body, theaterId);
        ApiResponseDto<ScreenDto> apiResponse =
                new ApiResponseDto<>(200, "screen update successfully", screen);
        return ResponseEntity.status(200).body(apiResponse);
    }

    @PatchMapping("/theater/screen/status")
    public ResponseEntity<ApiResponseDto<?>> screenStatusUpdate(
            HttpServletRequest request,
            @Valid @RequestBody ScreenStatusUpdateDto body
    ) {
        Long theaterId = (Long) request.getAttribute("theater-id");
        screenService.statusUpdate(body, theaterId);
        ApiResponseDto<?> apiResponse =
                new ApiResponseDto<>(200, "screen status update successfully", null);
        return ResponseEntity.status(200).body(apiResponse);
    }

    @PostMapping("/theater/screen/seats")
    public ResponseEntity<ApiResponseDto<SeatListDto>> seatCreate(HttpServletRequest request, @Valid @RequestBody SeatListCreateDto body) {
        Long theaterAdminId = (Long) request.getAttribute("auth-id");
        Long theaterId = (Long) request.getAttribute("theater-id");
        SeatListDto seatListDto = seatService.create(body, theaterId, theaterAdminId);
        ApiResponseDto<SeatListDto> apiResponse =
                new ApiResponseDto<>(201, "Seat create successfully", seatListDto);
        return ResponseEntity.status(201).body(apiResponse);
    }

    @GetMapping("/theater/screen/{screenId}/seats")
    public ResponseEntity<ApiResponseDto<List<SeatDto>>> getMyTheaterScreen(
            HttpServletRequest request,
            @PathVariable("screenId") Long screenId
    ) {
        Long theaterId = (Long) request.getAttribute("theater-id");
        List<SeatDto> screens = seatService.getSeatByScreen(theaterId, screenId);
        ApiResponseDto<List<SeatDto>> apiResponse =
                new ApiResponseDto<>(200, "Theater screen seats fetch successfully", screens);
        return ResponseEntity.status(200).body(apiResponse);
    }

    @PatchMapping("/theater/screen/seat/status")
    public ResponseEntity<ApiResponseDto<?>> seatStatusUpdate(
            HttpServletRequest request,
            @Valid @RequestBody SeatStatusUpdateDto body
    ) {
        Long theaterId = (Long) request.getAttribute("theater-id");
        seatService.statusUpdate(body, theaterId);
        ApiResponseDto<?> apiResponse =
                new ApiResponseDto<>(200, "seat status update successfully", null);
        return ResponseEntity.status(200).body(apiResponse);
    }

    @PostMapping("/theater/screen/show-time")
    public ResponseEntity<ApiResponseDto<ShowTimeDto>> createShowTime(
            HttpServletRequest request,
            @Valid @RequestBody ShowTimeCreateDto body
    ) {
        Long theaterId = (Long) request.getAttribute("theater-id");
        ShowTimeDto showTimeDto = showTimeService.create(body, theaterId);
        ApiResponseDto<ShowTimeDto> apiResponse =
                new ApiResponseDto<>(201, "Show time create successfully", showTimeDto);
        return ResponseEntity.status(201).body(apiResponse);

    }

    @PostMapping("/theater/screen/seat-category")
    public ResponseEntity<ApiResponseDto<ScreenSeatCategoryDto>> seatCategory(HttpServletRequest request,
                                                                              @Valid @RequestBody ScreenCategoryCreateDto body) {
        Long theaterAdminId = (Long) request.getAttribute("auth-id");
        Long theaterId = (Long) request.getAttribute("theater-id");
        ScreenSeatCategoryDto screenSeatCategoryDto = screenService.addCategory(body, theaterId, theaterAdminId);
        ApiResponseDto<ScreenSeatCategoryDto> apiResponse =
                new ApiResponseDto<>(201, "Screen Seat Category add successfully", screenSeatCategoryDto);
        return ResponseEntity.status(201).body(apiResponse);
    }

    @GetMapping("/theater/screen/{screenId}/seat-category")
    public ResponseEntity<ApiResponseDto<List<ScreenSeatCategoryDto>>> seatCategoryList(HttpServletRequest request,
                                                                                        @PathVariable Long screenId) {
        Long theaterId = (Long) request.getAttribute("theater-id");
        List<ScreenSeatCategoryDto> screenSeatCategoryDto = screenService.screenSeatCategoryList(screenId, theaterId);
        ApiResponseDto<List<ScreenSeatCategoryDto>> apiResponse =
                new ApiResponseDto<>(200, "Screen Seat Category list fetch successfully", screenSeatCategoryDto);
        return ResponseEntity.status(200).body(apiResponse);
    }

}

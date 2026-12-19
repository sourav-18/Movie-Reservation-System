package com.ms.backend.controllers;

import com.ms.backend.dtos.request.BookSeatDto;
import com.ms.backend.services.SeatService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/seats")
@RequiredArgsConstructor
public class SeatController {

    private final SeatService seatService;

    @PostMapping("/booked")
    public Object bookSeats(
            HttpServletRequest request,
            @Valid @RequestBody BookSeatDto body
    ) {
        Long userId = (Long) request.getAttribute("auth-id");
        return seatService.bookSeat(body, userId);
    }
}

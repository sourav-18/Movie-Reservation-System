package com.ms.backend.controllers;

import com.ms.backend.dtos.request.EmailOtpSentDto;
import com.ms.backend.dtos.request.TheaterCreateDto;
import com.ms.backend.dtos.response.ApiResponseDto;
import com.ms.backend.dtos.response.TheaterDto;
import com.ms.backend.services.EmailOtpService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/otp")
@RequiredArgsConstructor
public class OtpController {

    private final EmailOtpService emailOtpService;

    @PostMapping("/email")
    public ResponseEntity<ApiResponseDto<Void>> sentEmailOtp(@Valid @RequestBody EmailOtpSentDto body) {
        emailOtpService.sendOtp(body);
        ApiResponseDto<Void> apiResponse =
                new ApiResponseDto<>(200, "Otp sent successfully", null);
        return ResponseEntity.status(200).body(apiResponse);
    }
}

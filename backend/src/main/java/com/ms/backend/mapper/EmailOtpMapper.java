package com.ms.backend.mapper;

import com.ms.backend.dtos.request.EmailOtpSentDto;
import com.ms.backend.entities.EmailOtp;

public class EmailOtpMapper {
    public static EmailOtp toEntity(EmailOtpSentDto body, Integer otp) {
        return EmailOtp.builder()
                .email(body.getEmail())
                .otpType(body.getOtpType())
                .isUsed(false)
                .otp(otp).build();
    }
}

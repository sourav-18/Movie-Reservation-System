package com.ms.backend.dtos.request;

import com.ms.backend.entities.types.EmailOtpType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailOtpSentDto {

    @Email
    @NotBlank
    private String email;

    @NotNull
    private EmailOtpType otpType;
}

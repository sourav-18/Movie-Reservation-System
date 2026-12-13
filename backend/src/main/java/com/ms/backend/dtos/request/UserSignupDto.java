package com.ms.backend.dtos.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSignupDto {
    @Size(max = 100, min = 2)
    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    @Size(max = 100, min = 2)
    @NotBlank
    private String password;

    @NotNull
    @Min(value = 1000, message = "otp be a 4-digit number")
    @Max(value = 9999, message = "otp be a 4-digit number")
    private Integer otp;
}

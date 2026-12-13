package com.ms.backend.exceptions;

public class InvalidOtpException extends RuntimeException {
    public InvalidOtpException(Integer otp,String mediumId) {
        super("Invalid otp");
    }
}

package com.ms.backend.exceptions;

public class ScreenNameAlreadyExist extends RuntimeException {
    public ScreenNameAlreadyExist(String message) {
        super(message);
    }
}

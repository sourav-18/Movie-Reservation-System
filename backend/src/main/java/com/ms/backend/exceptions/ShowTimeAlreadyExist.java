package com.ms.backend.exceptions;

import java.time.LocalDate;
import java.time.LocalTime;

public class ShowTimeAlreadyExist extends RuntimeException {
    public ShowTimeAlreadyExist(LocalTime startTime,LocalDate startDate) {
        super(String.format(
                "StartTime %s  already exist this date %s",
                startTime,
                startDate
        ));
    }
}

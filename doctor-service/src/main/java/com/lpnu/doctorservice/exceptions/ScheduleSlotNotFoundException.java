package com.lpnu.doctorservice.exceptions;

public class ScheduleSlotNotFoundException extends RuntimeException {
    public ScheduleSlotNotFoundException(String message) {
        super(message);
    }
}

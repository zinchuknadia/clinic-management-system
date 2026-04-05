package com.lpnu.MedicalClinic.exceptions;

public class ScheduleSlotNotFoundException extends RuntimeException {
    public ScheduleSlotNotFoundException(String message) {
        super(message);
    }
}

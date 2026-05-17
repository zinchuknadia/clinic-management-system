package com.lpnu.appointmentservice.exceptions;

public class AppointmentLimitExceededException extends RuntimeException {
    public AppointmentLimitExceededException(String message) {
        super(message);
    }
}

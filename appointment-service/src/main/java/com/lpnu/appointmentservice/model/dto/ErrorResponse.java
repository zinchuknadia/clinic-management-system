package com.lpnu.appointmentservice.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
public class ErrorResponse {
    private String status;
    private String message;
    private String path;
    private Timestamp timestamp;

    public ErrorResponse(String status, String message, String path) {
        this.status = status;
        this.message = message;
        this.path = path;
        this.timestamp = new Timestamp(System.currentTimeMillis());
    }
}

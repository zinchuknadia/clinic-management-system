package com.lpnu.MedicalClinic.model.dto;

import java.sql.Timestamp;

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

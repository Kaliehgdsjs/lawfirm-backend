package com.example.lawfirmbackend.dto;

import java.time.LocalDateTime;

public class ErrorResponse {

    private final String status;
    private final String message;
    private final LocalDateTime timestamp;

    public ErrorResponse(String status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}

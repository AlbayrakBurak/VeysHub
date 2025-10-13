package com.veyscode.veyshub.common.dto;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class Error {
    private String message;



    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    private final LocalDateTime timestamp=LocalDateTime.now();
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    private HttpStatus status;
}

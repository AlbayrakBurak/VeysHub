package com.veyscode.veyshub.exception;

import org.springframework.http.HttpStatus;

public class AbstractExceptionHandler extends RuntimeException {
    private HttpStatus httpStatus;
    public AbstractExceptionHandler(String message, HttpStatus status) {
        super(message);
    }
}

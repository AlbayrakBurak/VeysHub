package com.veyscode.veyshub.common.exception;

import org.springframework.http.HttpStatus;

public class AbstractExceptionHandler extends RuntimeException {
    private HttpStatus httpStatus;
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
    public AbstractExceptionHandler(String message, HttpStatus status) {
        super(message);
    }
}

package com.veyscode.veyshub.common.exception;

import org.springframework.http.HttpStatus;

public class TaskNotFoundException extends AbstractExceptionHandler {
    public TaskNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}

package com.veyscode.veyshub.common.exception;

import org.springframework.http.HttpStatus;

public class CompanyNotFoundException extends AbstractExceptionHandler {
    public CompanyNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}

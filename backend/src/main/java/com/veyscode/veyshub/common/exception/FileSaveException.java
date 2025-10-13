package com.veyscode.veyshub.common.exception;

import org.springframework.http.HttpStatus;

public class FileSaveException extends AbstractExceptionHandler {
    public FileSaveException(String message) {
        super(message,HttpStatus.NOT_ACCEPTABLE);
    }
}

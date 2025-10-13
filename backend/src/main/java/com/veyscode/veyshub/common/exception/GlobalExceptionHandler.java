package com.veyscode.veyshub.common.exception;

import com.veyscode.veyshub.common.dto.Error;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AbstractExceptionHandler.class)
    public Error handleAbstractExceptionHandler(AbstractExceptionHandler handler){
        Error error = new Error();
        error.setMessage(handler.getMessage());
        error.setStatus(handler.getHttpStatus());
        return error;
    }
    @ExceptionHandler(NullPointerException.class)
    public Error handleNullPointerException(NullPointerException exception){
        Error error = new Error();
        error.setMessage(exception.getMessage());
        error.setStatus(HttpStatus.NOT_ACCEPTABLE);
        return error;
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Error handleMethodArgumentNotValidException(MethodArgumentNotValidException exception){
        Error error = new Error();
        error.setMessage(exception.getMessage());
        error.setStatus(HttpStatus.BAD_REQUEST);
        return error;
}
    @ExceptionHandler(Exception.class)
    public Error handleException(Exception exception){
        Error error = new Error();
        error.setMessage(exception.getMessage());
        error.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        return error;
    }


}

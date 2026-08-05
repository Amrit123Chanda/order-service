package com.practice.orderservice.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public String resourceNotFound(ResourceNotFoundException ex) {
        return "An exception occurred: " + ex.getMessage();
    }

    @ExceptionHandler(InvalidOrderException.class)
    public String invalidOrderException(InvalidOrderException ex) {
        return "An exception occurred: " + ex.getMessage();
    }

    @ExceptionHandler(Exception.class)
    public String handleException(Exception ex) {
        return "An exception occurred: " + ex.getMessage();
    }


}

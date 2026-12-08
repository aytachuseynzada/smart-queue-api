package com.example.smartqueue.controller;

import com.example.smartqueue.exception.*;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(CustomerNotFoundException.class)
    public ErrorResponse handleException(CustomerNotFoundException ex) {
        return new ErrorResponse("customer.not.found", ex.getMessage());
    }

    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(CustomerPositionNotFoundException.class)
    public ErrorResponse handleException(CustomerPositionNotFoundException ex) {
        return new ErrorResponse("customer.position.not.found", ex.getMessage());
    }

    @ResponseStatus(CONFLICT)
    @ExceptionHandler(CustomerNotWaitingException.class)
    public ErrorResponse handleException(CustomerNotWaitingException ex) {
        return new ErrorResponse("customer.not.waiting", ex.getMessage());
    }

    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(QueueEmptyException.class)
    public ErrorResponse handleException(QueueEmptyException ex) {
        return new ErrorResponse("queue.empty", ex.getMessage());
    }
}

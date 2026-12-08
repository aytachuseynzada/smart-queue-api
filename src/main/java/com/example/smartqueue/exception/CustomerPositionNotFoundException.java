package com.example.smartqueue.exception;

public class CustomerPositionNotFoundException extends RuntimeException {
    public CustomerPositionNotFoundException(String message) {
        super(message);
    }
}

package com.example.smartqueue.exception;

public class CustomerNotWaitingException extends RuntimeException {
    public CustomerNotWaitingException(String message) {
        super(message);
    }
}

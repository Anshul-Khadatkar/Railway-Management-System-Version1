package com.railway.booking_service.exception;

public class InvalidPassengerCountException extends RuntimeException {
    public InvalidPassengerCountException(String message) {
        super(message);
    }
}

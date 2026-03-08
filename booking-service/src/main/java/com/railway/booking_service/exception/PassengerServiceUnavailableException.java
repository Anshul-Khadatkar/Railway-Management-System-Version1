package com.railway.booking_service.exception;

public class PassengerServiceUnavailableException extends RuntimeException {
    public PassengerServiceUnavailableException(String message) {
        super(message);
    }
}

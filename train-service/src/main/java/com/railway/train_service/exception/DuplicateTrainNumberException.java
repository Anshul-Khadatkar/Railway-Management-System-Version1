package com.railway.train_service.exception;

public class DuplicateTrainNumberException extends RuntimeException {
    public DuplicateTrainNumberException(String message) {
        super(message);
    }
}
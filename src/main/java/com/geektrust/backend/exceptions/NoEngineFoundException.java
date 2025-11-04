package com.geektrust.backend.exceptions;

public class NoEngineFoundException extends RuntimeException {
    public NoEngineFoundException(String message) {
        super(message);
    }
    public NoEngineFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
}

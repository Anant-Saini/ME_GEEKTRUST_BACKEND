package com.geektrust.backend.exceptions;

public class RouteNotFoundException extends RuntimeException {
    public RouteNotFoundException(String message) {
        super(message);
    }
    public RouteNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
}

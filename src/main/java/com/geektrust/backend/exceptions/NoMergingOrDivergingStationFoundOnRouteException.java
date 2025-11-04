package com.geektrust.backend.exceptions;

public class NoMergingOrDivergingStationFoundOnRouteException extends RuntimeException {
    
    public NoMergingOrDivergingStationFoundOnRouteException(String message) {
        super(message);
    }
    public NoMergingOrDivergingStationFoundOnRouteException(String message, Throwable cause) {
        super(message, cause);
    }

}

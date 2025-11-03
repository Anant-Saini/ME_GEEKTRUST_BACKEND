package com.geektrust.backend.exceptions;

public class NoMergingOrDivergingStationFoundOnRoute extends RuntimeException {
    
    public NoMergingOrDivergingStationFoundOnRoute(String message) {
        super(message);
    }
    public NoMergingOrDivergingStationFoundOnRoute(String message, Throwable cause) {
        super(message, cause);
    }

}

package com.learning.tickethub.events.exceptions;

public class ExceedVenueCapacityException extends RuntimeException {
    public ExceedVenueCapacityException() {
        super("The event capability cannot be greater than the venue capability");
    }
}

package com.learning.tickethub.venues.exceptions;

public class AboveMaximumCapabilityException extends RuntimeException {
    public AboveMaximumCapabilityException(int maxCapability) {
        super("The venue maximum size cannot above " + maxCapability);
    }
}

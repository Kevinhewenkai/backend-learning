package com.learning.tickethub.venues.exceptions;

import java.util.UUID;

public class UnknownVenueException extends RuntimeException {

    public UnknownVenueException(UUID id) {
        super("Venue with id: " + id.toString() + " does not exist");
    }
}

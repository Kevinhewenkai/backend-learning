package com.learning.tickethub.venues.exceptions;

public class DuplicateVenueException extends RuntimeException {

    public DuplicateVenueException(String name, String city) {
        super("Venue with name: " + name + " and city: " + city + " already existed;");
    }
}

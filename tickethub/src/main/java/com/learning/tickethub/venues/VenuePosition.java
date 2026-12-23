package com.learning.tickethub.venues;

public record VenuePosition(
        String name,
        String city
) {
    public static VenuePosition from(Venue v) {
        return new VenuePosition(v.name(), v.city());
    }
}

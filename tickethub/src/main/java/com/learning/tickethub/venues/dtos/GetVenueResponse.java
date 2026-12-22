package com.learning.tickethub.venues.dtos;

import com.learning.tickethub.venues.Venue;

import java.util.UUID;

public record GetVenueResponse(
        UUID id,
        String name,
        String city,
        Integer capacity
) {
    public static GetVenueResponse from(Venue venue) {
        return new GetVenueResponse(
                venue.id(),
                venue.name(),
                venue.city(),
                venue.capacity()
        );
    }
}

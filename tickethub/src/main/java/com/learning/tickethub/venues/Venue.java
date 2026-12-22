package com.learning.tickethub.venues;

import lombok.Builder;

import java.util.UUID;

@Builder
public record Venue(
        UUID id,
        String name,
        String city,
        Integer capacity
) {
}

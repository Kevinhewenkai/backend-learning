package com.learning.tickethub.events;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record Event(
        UUID eventId,
        String title,
        Instant startsAt,
        Instant endsAt,
        Integer capacity,
        UUID venueId
) {
}

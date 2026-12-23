package com.learning.tickethub.events;

import lombok.Builder;

import java.time.LocalDate;
import java.util.UUID;

@Builder
public record Event(
        UUID eventId,
        String title,
        LocalDate startsAt,
        LocalDate endsAt,
        Integer capacity,
        UUID venueId
) {
}

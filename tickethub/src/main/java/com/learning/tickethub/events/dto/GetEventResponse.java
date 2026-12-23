package com.learning.tickethub.events.dto;

import com.learning.tickethub.events.Event;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record GetEventResponse(
        UUID eventId,
        String title,
        Instant startsAt,
        Instant endsAt,
        Integer capacity,
        UUID venueId
) {
    public static GetEventResponse from(Event e) {
        return GetEventResponse.builder()
                .eventId(e.eventId())
                .title(e.title())
                .startsAt(e.startsAt())
                .endsAt(e.endsAt())
                .capacity(e.capacity())
                .venueId(e.venueId())
                .build();
    }
}

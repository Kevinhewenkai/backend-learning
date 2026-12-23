package com.learning.tickethub.events.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

import java.time.Instant;
import java.util.UUID;

public record CreateEventRequest(
        @NotBlank @Size(max = 50) String title,
        @NotNull Instant startsAt,
        @NotNull Instant endsAt,
        @NotNull @Min(1) Integer capacity,
        @NotNull UUID venueId
) {
    @AssertTrue(message = "End day must after start day")
    @JsonIgnore
    boolean isEndAfterStart() {
        if (startsAt == null || endsAt == null) return true;
        return endsAt.isAfter(startsAt);
    }
}

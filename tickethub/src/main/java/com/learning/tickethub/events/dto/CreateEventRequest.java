package com.learning.tickethub.events.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.UUID;

public record CreateEventRequest(
        @NotBlank @Size(max = 50) String title,
        @NotNull LocalDate startsAt,
        @NotNull LocalDate endsAt,
        @NotNull @Max(200000) @Min(0) Integer capacity,
        @NotNull UUID venueId
) {
    @AssertTrue(message = "End day must after start day")
    @JsonIgnore
    boolean isEndAfterStart() {
        return endsAt.isAfter(startsAt);
    }

    @AssertTrue(message = "start day must after today")
    @JsonIgnore
    boolean isStartTimeOneDayAfterCurrentTime() {
        return startsAt.isAfter(LocalDate.now().plusDays(1));
    }
}

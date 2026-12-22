package com.learning.tickethub.venues;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;

@Builder
public record Venue(
        @NotNull UUID id,
        @NotBlank String name,
        @NotBlank String city,
        @Min(0) Integer capacity
) {
}

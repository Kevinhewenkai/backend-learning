package com.learning.tickethub.venues.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PostVenueRequest(
        @Size(max = 50) @NotBlank String name,
        @Size(max = 50) @NotBlank String city,
        @Min(0) @NotNull Integer capacity
) {
}

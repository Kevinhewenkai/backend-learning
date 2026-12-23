package com.learning.tickethub.venues.dtos;

import jakarta.validation.constraints.*;

public record PostVenueRequest(
        @Size(max = 50) @NotBlank String name,
        @Size(max = 50) @NotBlank String city,
        @Min(1) @Max(200000) @NotNull Integer capacity
) {
}

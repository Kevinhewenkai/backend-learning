package com.learning.tickethub.venues;

import jakarta.validation.constraints.Min;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "tickethub.venue")
public record VenueProperties(
        @DefaultValue("200000") @Min(1) int maxCapability
) {
}

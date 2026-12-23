package com.learning.tickethub.events;

import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.time.DurationMin;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;

@Validated
@ConfigurationProperties(prefix = "tickethub.event")
public record EventProperties(
        @DefaultValue("1d") @NotNull @DurationMin(seconds = 0) Duration period
) {
}

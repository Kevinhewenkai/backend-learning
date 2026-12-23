package com.learning.tickethub.venues;

import java.util.Locale;

/**
 * What makes two venues "the same": name and city, ignoring case and outer spaces.
 */
public record VenueKey(
        String name,
        String city
) {
    public VenueKey {
        name = normalise(name);
        city = normalise(city);
    }

    public static VenueKey from(Venue v) {
        return new VenueKey(v.name(), v.city());
    }

    // Locale.ROOT: the result must not depend on the language of the machine the app runs on
    private static String normalise(String text) {
        return text.strip().toLowerCase(Locale.ROOT);
    }
}

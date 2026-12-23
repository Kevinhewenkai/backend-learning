package com.learning.tickethub.venues;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VenueRepository {
    Optional<Venue> get(UUID id);

    List<Venue> list();

    /**
     * Saves the venue unless one with the same name and city exists.
     * Checking and saving are one atomic step.
     *
     * @return true if it was saved, false if the name and city were already taken
     */
    boolean addIfAbsent(Venue v);
}

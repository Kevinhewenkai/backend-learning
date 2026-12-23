package com.learning.tickethub.venues;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VenueRepository {
    Optional<Venue> get(UUID id);

    List<Venue> list();

    void put(UUID id, Venue v);

    boolean isDuplicate(Venue v);
}

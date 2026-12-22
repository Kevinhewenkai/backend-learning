package com.learning.tickethub.venues;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IVenue {
    Optional<Venue> get(UUID id);
    List<Venue> list();
    void put(UUID id, Venue v);
}

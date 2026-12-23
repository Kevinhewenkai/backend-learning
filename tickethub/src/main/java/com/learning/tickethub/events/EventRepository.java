package com.learning.tickethub.events;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EventRepository {
    void create(Event request);

    Optional<Event> get(UUID eventId);

    List<Event> list();
}

package com.learning.tickethub.events;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryRepository implements EventRepository {
    private final Map<UUID, Event> map;

    public InMemoryRepository() {
        this.map = new ConcurrentHashMap<>();
    }

    @Override
    public void create(Event event) {
        map.put(event.eventId(), event);
    }

    @Override
    public Optional<Event> get(UUID eventId) {
        return Optional.ofNullable(map.get(eventId));
    }

    @Override
    public List<Event> list() {
        return map.values().stream().toList();
    }
}

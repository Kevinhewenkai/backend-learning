package com.learning.tickethub.venues;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class VenueEntity implements IVenue{
    Map<UUID, Venue> map;


    public VenueEntity() {
        map = new ConcurrentHashMap<>();
    }

    public Optional<Venue> get(UUID id) {
        return Optional.ofNullable(map.get(id));
    }

    public List<Venue> list() {
        return map.values().stream().toList();
    }

    public void put(UUID id, Venue v) {
        map.put(id, v);
    }
}

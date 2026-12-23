package com.learning.tickethub.venues;

import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryVenueRepository implements VenueRepository {
    private final Map<UUID, Venue> map;
    private final Set<VenuePosition> set;


    public InMemoryVenueRepository() {
        map = new ConcurrentHashMap<>();
        set = ConcurrentHashMap.newKeySet();
    }

    public Optional<Venue> get(UUID id) {
        return Optional.ofNullable(map.get(id));
    }

    public List<Venue> list() {
        return map.values().stream().toList();
    }

    public void put(UUID id, Venue v) {
        map.put(id, v);
        set.add(VenuePosition.from(v));
    }

    @Override
    public boolean isDuplicate(Venue v) {
        return set.contains(VenuePosition.from(v));
    }
}

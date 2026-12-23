package com.learning.tickethub.venues;

import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryVenueRepository implements VenueRepository {
    private final Map<UUID, Venue> map;
    private final Set<VenueKey> keys;


    public InMemoryVenueRepository() {
        map = new ConcurrentHashMap<>();
        keys = ConcurrentHashMap.newKeySet();
    }

    public Optional<Venue> get(UUID id) {
        return Optional.ofNullable(map.get(id));
    }

    public List<Venue> list() {
        return map.values().stream().toList();
    }

    @Override
    public boolean addIfAbsent(Venue v) {
        // add() checks and claims the key in one step, so only one of many identical requests gets true
        if (!keys.add(VenueKey.from(v))) {
            return false;
        }
        map.put(v.id(), v);
        return true;
    }
}

package com.learning.tickethub.venues;

import com.learning.tickethub.venues.dtos.PostVenueRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class VenueService {
    Map<UUID, Venue> map;

    public VenueService() {
        this.map = new ConcurrentHashMap<>();
    }

    public Optional<Venue> getVenue(UUID id) {
        return Optional.ofNullable(map.get(id));
    }

    public Venue createVenue(PostVenueRequest request) {
        UUID id = UUID.randomUUID();
        Venue venue = Venue.builder()
                .id(id)
                .name(request.name())
                .capacity(request.capacity())
                .city(request.city())
                .build();
        map.put(id, venue);
        return venue;
    }

    public List<Venue> listVenues() {
        return this.map.values().stream().toList();
    }
}

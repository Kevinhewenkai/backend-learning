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
    private IVenue venueEntity;

    public VenueService(IVenue venueEntity) {
        this.venueEntity = venueEntity;
    }

    public Optional<Venue> getVenue(UUID id) {
        return venueEntity.get(id);
    }

    public Venue createVenue(PostVenueRequest request) {
        UUID id = UUID.randomUUID();
        Venue venue = Venue.builder()
                .id(id)
                .name(request.name())
                .capacity(request.capacity())
                .city(request.city())
                .build();
        venueEntity.put(id, venue);
        return venue;
    }

    public List<Venue> listVenues() {
        return venueEntity.list();
    }
}

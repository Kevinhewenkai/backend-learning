package com.learning.tickethub.venues;

import com.learning.tickethub.venues.dtos.PostVenueRequest;
import com.learning.tickethub.venues.exceptions.DuplicateVenueException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class VenueService {
    private final VenueRepository repository;

    public VenueService(VenueRepository repository) {
        this.repository = repository;
    }

    public Optional<Venue> getVenue(UUID id) {
        return repository.get(id);
    }

    public Venue createVenue(PostVenueRequest request) {
        UUID id = UUID.randomUUID();
        Venue venue = Venue.builder()
                .id(id)
                .name(request.name())
                .capacity(request.capacity())
                .city(request.city())
                .build();

        if (repository.isDuplicate(venue)) {
            throw new DuplicateVenueException(request.name(), request.city());
        }

        repository.put(id, venue);
        return venue;
    }

    public List<Venue> listVenues() {
        return repository.list();
    }
}

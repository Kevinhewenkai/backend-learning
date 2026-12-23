package com.learning.tickethub.venues;

import com.learning.tickethub.venues.dtos.PostVenueRequest;
import com.learning.tickethub.venues.exceptions.AboveMaximumCapabilityException;
import com.learning.tickethub.venues.exceptions.DuplicateVenueException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class VenueService {
    private final VenueRepository repository;
    private final int maxCapability;

    public VenueService(VenueRepository repository, @Value("${tickethub.venue.max-capability:200000}") int maxCapability) {
        this.repository = repository;
        this.maxCapability = maxCapability;
    }

    public Optional<Venue> getVenue(UUID id) {
        return repository.get(id);
    }

    public Venue createVenue(PostVenueRequest request) {
        if (request.capacity() > maxCapability) {
            throw new AboveMaximumCapabilityException(maxCapability);
        }

        Venue venue = Venue.builder()
                .id(UUID.randomUUID())
                .name(request.name())
                .capacity(request.capacity())
                .city(request.city())
                .build();

        if (!repository.addIfAbsent(venue)) {
            throw new DuplicateVenueException(request.name(), request.city());
        }

        return venue;
    }

    public List<Venue> listVenues() {
        return repository.list();
    }
}

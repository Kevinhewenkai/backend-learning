package com.learning.tickethub.venues;

import com.learning.tickethub.venues.dtos.PostVenueRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/venues")
public class VenueController {
    private final VenueService venueService;

    public VenueController(VenueService venueService) {
        this.venueService = venueService;
    }

    @GetMapping("/{id}")
    ResponseEntity<Venue> getVenue(@PathVariable UUID id) {
        return venueService.getVenue(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    ResponseEntity<List<Venue>> listVenues() {
        List<Venue> list = venueService.listVenues();
        if (list.isEmpty()) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(list);
    }

    @PostMapping
    ResponseEntity<Venue> createVenue(@Valid  @RequestBody PostVenueRequest body) {
        return ResponseEntity.status(201).body(venueService.createVenue(body));
    }
}

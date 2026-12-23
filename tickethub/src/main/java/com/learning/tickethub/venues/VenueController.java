package com.learning.tickethub.venues;

import com.learning.tickethub.venues.dtos.GetVenueResponse;
import com.learning.tickethub.venues.dtos.PostVenueRequest;
import com.learning.tickethub.venues.exceptions.UnknownVenueException;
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
    ResponseEntity<GetVenueResponse> getVenue(@PathVariable UUID id) {
        return venueService.getVenue(id)
                .map(GetVenueResponse::from)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new UnknownVenueException(id));
    }

    @GetMapping
    List<GetVenueResponse> listVenues() {
        return venueService.listVenues().stream()
                .map(GetVenueResponse::from)
                .toList();
    }

    @PostMapping
    ResponseEntity<GetVenueResponse> createVenue(@Valid @RequestBody PostVenueRequest body) {
        GetVenueResponse responseBody = GetVenueResponse.from(venueService.createVenue(body));
        return
                ResponseEntity
                        .status(201)
                        .header("location", "/venues/" + responseBody.id())
                        .body(responseBody);
    }
}

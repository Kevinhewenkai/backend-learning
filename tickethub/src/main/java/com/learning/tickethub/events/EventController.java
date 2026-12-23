package com.learning.tickethub.events;

import com.learning.tickethub.events.dto.CreateEventRequest;
import com.learning.tickethub.events.dto.GetEventResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    ResponseEntity<GetEventResponse> createEvent(@RequestBody @Valid CreateEventRequest request) {
        GetEventResponse responseBody = GetEventResponse.from(eventService.createEvent(request));
        return ResponseEntity
                .status(201)
                .header("Location", "/events/" + responseBody.eventId())
                .body(responseBody);
    }

    @GetMapping("/{id}")
    GetEventResponse getEvent(@PathVariable UUID id) {
        return GetEventResponse.from(eventService.getEvent(id));
    }


    @GetMapping
    List<GetEventResponse> listEvent() {
        return eventService.listEvent().stream().map(GetEventResponse::from).toList();
    }
}

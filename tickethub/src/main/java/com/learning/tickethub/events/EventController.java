package com.learning.tickethub.events;

import com.learning.tickethub.events.dto.CreateEventRequest;
import com.learning.tickethub.events.dto.GetEventResponse;
import jakarta.validation.Valid;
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
    GetEventResponse createEvent(@RequestBody @Valid CreateEventRequest request) {
        return GetEventResponse.from(eventService.createEvent(request));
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

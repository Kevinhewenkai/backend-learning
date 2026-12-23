package com.learning.tickethub.events;

import com.learning.tickethub.events.dto.CreateEventRequest;
import com.learning.tickethub.events.exceptions.EventStartTimeWithOneDayException;
import com.learning.tickethub.events.exceptions.ExceedVenueCapacityException;
import com.learning.tickethub.events.exceptions.UnknownEventException;
import com.learning.tickethub.venues.VenueRepository;
import com.learning.tickethub.venues.exceptions.UnknownVenueException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class EventService {
    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;
    private final Clock clock;
    private final Duration period;

    public EventService(
            EventRepository eventRepository,
            VenueRepository venueRepository,
            Clock clock,
            @Value("${tickethub.event.period:1d}") Duration period) {
        this.eventRepository = eventRepository;
        this.venueRepository = venueRepository;
        this.clock = clock;
        this.period = period;
    }


    public Event createEvent(CreateEventRequest request) {
        var venue = venueRepository.get(request.venueId());
        if (venue.isEmpty()) {
            throw new UnknownVenueException(request.venueId());
        }

        if (request.capacity() > venue.get().capacity()) {
            throw new ExceedVenueCapacityException();
        }

        if (request.startsAt().isBefore(Instant.now(clock).plus(period))) {
            throw new EventStartTimeWithOneDayException();
        }

        Event event = Event.builder()
                .eventId(UUID.randomUUID())
                .venueId(request.venueId())
                .capacity(request.capacity())
                .title(request.title())
                .startsAt(request.startsAt())
                .endsAt(request.endsAt())
                .build();

        eventRepository.create(event);
        return event;
    }

    public Event getEvent(UUID eventId) {
        var event = eventRepository.get(eventId);

        if (event.isEmpty()) {
            throw new UnknownEventException(eventId);
        }

        return event.get();
    }


    public List<Event> listEvent() {
        return eventRepository.list();
    }
}

package com.learning.tickethub.events.exceptions;

import java.util.UUID;

public class UnknownEventException extends RuntimeException {

    public UnknownEventException(UUID id) {
        super("Event with id: " + id.toString() + " does not exist");
    }
}

package com.learning.tickethub.events.exceptions;

public class EventStartTimeWithOneDayException extends RuntimeException {
    public EventStartTimeWithOneDayException() {
        super("The event start time should be after at least 1 day from now");
    }
}

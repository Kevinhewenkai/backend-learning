package com.learning.tickethub.events;

import com.learning.tickethub.events.exceptions.EventStartTimeWithOneDayException;
import com.learning.tickethub.events.exceptions.ExceedVenueCapacityException;
import com.learning.tickethub.events.exceptions.UnknownEventException;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(1)
public class EventExceptionHandler {

    @ExceptionHandler(ExceedVenueCapacityException.class)
    ProblemDetail onExceed(Exception e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(UnknownEventException.class)
    ProblemDetail onUnknown(Exception e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(EventStartTimeWithOneDayException.class)
    ProblemDetail onStartTimeConflicts(Exception e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}

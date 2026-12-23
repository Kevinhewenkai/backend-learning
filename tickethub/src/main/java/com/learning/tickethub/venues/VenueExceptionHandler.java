package com.learning.tickethub.venues;

import com.learning.tickethub.venues.exceptions.AboveMaximumCapabilityException;
import com.learning.tickethub.venues.exceptions.DuplicateVenueException;
import com.learning.tickethub.venues.exceptions.UnknownVenueException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)   // checked before GlobalExceptionHandler's catch-all
public class VenueExceptionHandler {
    @ExceptionHandler(DuplicateVenueException.class)
    ProblemDetail onDuplicateVenue(Exception e) {
        var p = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        p.setTitle("Duplicate venue");
        return p;
    }

    @ExceptionHandler(UnknownVenueException.class)
    ProblemDetail onGetUnknownVenueException(Exception e) {
        var p = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        p.setTitle("Unknown venue");
        return p;
    }

    @ExceptionHandler(AboveMaximumCapabilityException.class)
    ProblemDetail onAboveMaximumCapability(Exception e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}

package pl.wsb.carrental.rental.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.carrental.rental.application.CarUnavailableException;
import pl.wsb.carrental.rental.application.InvalidRentalPeriodException;
import pl.wsb.carrental.rental.application.RentalNotFoundException;

/**
 * Wspólna obsługa błędów API: własne wyjątki serwisu zamienia na standardowy ProblemDetail.
 */
@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(RentalNotFoundException.class)
    public ProblemDetail notFound(RentalNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(CarUnavailableException.class)
    public ProblemDetail carUnavailable(CarUnavailableException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(InvalidRentalPeriodException.class)
    public ProblemDetail invalidPeriod(InvalidRentalPeriodException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
    }
}

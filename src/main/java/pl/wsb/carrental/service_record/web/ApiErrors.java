package pl.wsb.carrental.service_record.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.carrental.service_record.application.CarNotFoundException;

/**
 * Wspólna obsługa błędów API: własny wyjątek serwisu zamienia na ProblemDetail.
 */
@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(CarNotFoundException.class)
    public ProblemDetail carNotFound(CarNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}

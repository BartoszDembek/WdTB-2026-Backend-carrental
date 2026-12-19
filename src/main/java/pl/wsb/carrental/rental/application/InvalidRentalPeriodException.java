package pl.wsb.carrental.rental.application;

import java.time.LocalDate;

public class InvalidRentalPeriodException extends RuntimeException {

    public InvalidRentalPeriodException(LocalDate startDate, LocalDate endDate) {
        super("Data zakończenia (" + endDate + ") nie może być wcześniejsza niż data rozpoczęcia (" + startDate + ")");
    }
}

package pl.wsb.carrental.rental.application;

public class RentalNotFoundException extends RuntimeException {
    public RentalNotFoundException(Long id) {
        super("Wynajem o id " + id + " nie istnieje");
    }
}
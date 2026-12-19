package pl.wsb.carrental.rental.application;

public class CarUnavailableException extends RuntimeException {

    public CarUnavailableException(String plateNumber) {
        super("Samochód o numerze rejestracyjnym " + plateNumber + " nie jest dostępny do wynajmu");
    }
}

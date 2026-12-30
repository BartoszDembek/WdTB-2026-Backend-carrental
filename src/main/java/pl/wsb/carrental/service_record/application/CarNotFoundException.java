package pl.wsb.carrental.service_record.application;

public class CarNotFoundException extends RuntimeException {

    public CarNotFoundException(Long id) {
        super("Samochód o id " + id + " nie istnieje");
    }
}

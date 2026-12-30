package pl.wsb.carrental.rental.application;

import pl.wsb.carrental.rental.entity.Rental;
import pl.wsb.carrental.rental.entity.RentalStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RentalDTO {

    private final Long id;
    private final String reservationNumber;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String pickupCity;
    private final BigDecimal totalPrice;
    private final RentalStatus status;

    public RentalDTO(Long id, String reservationNumber, LocalDate startDate, LocalDate endDate,
                     String pickupCity, BigDecimal totalPrice, RentalStatus status) {
        this.id = id;
        this.reservationNumber = reservationNumber;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pickupCity = pickupCity;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public static RentalDTO from(Rental r) {
        return new RentalDTO(
                r.getId(),
                r.getReservationNumber(),
                r.getStartDate(),
                r.getEndDate(),
                r.getPickupCity(),
                r.getTotalPrice(),
                r.getStatus()
        );
    }

    // gettery
    public Long getId() { return id; }
    public String getReservationNumber() { return reservationNumber; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getPickupCity() { return pickupCity; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public RentalStatus getStatus() { return status; }
}
package pl.wsb.carrental.rental.dto;

import pl.wsb.carrental.car.entity.Car;
import pl.wsb.carrental.customer.entity.Customer;
import pl.wsb.carrental.rental.entity.Rental;
import pl.wsb.carrental.rental.entity.RentalStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO odpowiedzi wynajmu: dane z encji Rental oraz wybrane pola powiązanych encji.
 */
public class RentalResponseDTO {

    private final Long id;
    private final String reservationNumber;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String pickupCity;
    private final BigDecimal totalPrice;
    private final RentalStatus status;
    private final Long customerId;
    private final String customerName;
    private final Long carId;
    private final String carBrand;
    private final String carModel;
    private final String carPlateNumber;

    public RentalResponseDTO(Long id, String reservationNumber, LocalDate startDate, LocalDate endDate,
                             String pickupCity, BigDecimal totalPrice, RentalStatus status,
                             Long customerId, String customerName, Long carId,
                             String carBrand, String carModel, String carPlateNumber) {
        this.id = id;
        this.reservationNumber = reservationNumber;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pickupCity = pickupCity;
        this.totalPrice = totalPrice;
        this.status = status;
        this.customerId = customerId;
        this.customerName = customerName;
        this.carId = carId;
        this.carBrand = carBrand;
        this.carModel = carModel;
        this.carPlateNumber = carPlateNumber;
    }

    /** Mapowanie encji na DTO w jednym miejscu; wołane w serwisie w ramach transakcji. */
    public static RentalResponseDTO from(Rental r) {
        Customer customer = r.getCustomer();
        Car car = r.getCar();
        return new RentalResponseDTO(
                r.getId(),
                r.getReservationNumber(),
                r.getStartDate(),
                r.getEndDate(),
                r.getPickupCity(),
                r.getTotalPrice(),
                r.getStatus(),
                customer == null ? null : customer.getId(),
                customer == null ? null : customer.getFullName(),
                car == null ? null : car.getId(),
                car == null ? null : car.getBrand(),
                car == null ? null : car.getModel(),
                car == null ? null : car.getPlateNumber());
    }

    public Long getId() {
        return id;
    }

    public String getReservationNumber() {
        return reservationNumber;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getPickupCity() {
        return pickupCity;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public RentalStatus getStatus() {
        return status;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Long getCarId() {
        return carId;
    }

    public String getCarBrand() {
        return carBrand;
    }

    public String getCarModel() {
        return carModel;
    }

    public String getCarPlateNumber() {
        return carPlateNumber;
    }
}

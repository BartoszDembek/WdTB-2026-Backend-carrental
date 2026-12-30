package pl.wsb.carrental.service_record.application;

import pl.wsb.carrental.car.entity.Car;
import pl.wsb.carrental.service_record.entity.ServiceRecord;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ServiceRecordDTO {

    private final Long id;
    private final LocalDate serviceDate;
    private final String description;
    private final BigDecimal cost;
    private final Long carId;
    private final String carBrand;
    private final String carModel;
    private final String carPlateNumber;

    public ServiceRecordDTO(Long id, LocalDate serviceDate, String description, BigDecimal cost,
                            Long carId, String carBrand, String carModel, String carPlateNumber) {
        this.id = id;
        this.serviceDate = serviceDate;
        this.description = description;
        this.cost = cost;
        this.carId = carId;
        this.carBrand = carBrand;
        this.carModel = carModel;
        this.carPlateNumber = carPlateNumber;
    }

    /** Mapowanie encji na DTO w jednym miejscu; wołane w serwisie. */
    public static ServiceRecordDTO from(ServiceRecord r) {
        Car car = r.getCar();
        return new ServiceRecordDTO(
                r.getId(),
                r.getServiceDate(),
                r.getDescription(),
                r.getCost(),
                car == null ? null : car.getId(),
                car == null ? null : car.getBrand(),
                car == null ? null : car.getModel(),
                car == null ? null : car.getPlateNumber());
    }

    public Long getId() {
        return id;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getCost() {
        return cost;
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

package pl.wsb.carrental.service_record.entity;

import jakarta.persistence.*;
import jakarta.persistence.FetchType;
import pl.wsb.carrental.car.entity.Car;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class ServiceRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "service_date", nullable = false)
    private LocalDate serviceDate;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "cost")
    private BigDecimal cost;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "car_id")
    private Car car;

    protected ServiceRecord() {
    }

    public ServiceRecord(LocalDate serviceDate, String description, BigDecimal cost, Car car) {
        this.serviceDate = serviceDate;
        this.description = description;
        this.cost = cost;
        this.car = car;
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

    public Car getCar() {
        return car;
    }
}

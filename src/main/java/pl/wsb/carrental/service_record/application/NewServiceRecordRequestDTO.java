package pl.wsb.carrental.service_record.application;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

// DTO żądania: dane od klienta; serwis odczyta je getterami
public class NewServiceRecordRequestDTO {

    @NotNull
    @Positive
    private Long carId;

    @NotNull
    @PastOrPresent
    private LocalDate serviceDate;

    @NotBlank
    @Size(max = 255)
    private String description;

    @NotNull
    @PositiveOrZero
    private BigDecimal cost;

    public Long getCarId() {
        return carId;
    }

    public void setCarId(Long carId) {
        this.carId = carId;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }
}

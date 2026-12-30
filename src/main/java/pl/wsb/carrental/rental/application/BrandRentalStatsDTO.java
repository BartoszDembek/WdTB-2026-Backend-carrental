package pl.wsb.carrental.rental.application;

import java.math.BigDecimal;

public class BrandRentalStatsDTO {

    private final String brand;
    private final long rentalCount;
    private final BigDecimal totalRevenue;

    public BrandRentalStatsDTO(String brand, long rentalCount, BigDecimal totalRevenue) {
        this.brand = brand;
        this.rentalCount = rentalCount;
        this.totalRevenue = totalRevenue;
    }

    public String getBrand() { return brand; }
    public long getRentalCount() { return rentalCount; }
    public BigDecimal getTotalRevenue() { return totalRevenue; }
}
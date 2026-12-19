package pl.wsb.carrental.rental.dto;

import pl.wsb.carrental.rental.repository.BrandRentalStats;

import java.math.BigDecimal;

/**
 * DTO odpowiedzi raportu P3: marka, liczba wynajmów i suma przychodu.
 */
public class BrandRentalStatsResponseDTO {

    private final String brand;
    private final Long rentalCount;
    private final BigDecimal totalRevenue;

    public BrandRentalStatsResponseDTO(String brand, Long rentalCount, BigDecimal totalRevenue) {
        this.brand = brand;
        this.rentalCount = rentalCount;
        this.totalRevenue = totalRevenue;
    }

    public static BrandRentalStatsResponseDTO from(BrandRentalStats stats) {
        return new BrandRentalStatsResponseDTO(stats.getBrand(), stats.getRentalCount(), stats.getTotalRevenue());
    }

    public String getBrand() {
        return brand;
    }

    public Long getRentalCount() {
        return rentalCount;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
}

package pl.wsb.carrental.rental.repository;

import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface BrandRentalStats {
    String getBrand();
    Long getRentalCount();
    BigDecimal getTotalRevenue();

    @Query("""
       select c.brand as brand,
              count(r) as rentalCount,
              sum(r.totalPrice) as totalRevenue
       from Rental r join r.car c
       group by c.brand
       order by sum(r.totalPrice) desc
       """)
    List<BrandRentalStats> findRentalStatsByBrand();
}


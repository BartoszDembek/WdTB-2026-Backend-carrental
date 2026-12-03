package pl.wsb.carrental.rental.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.carrental.rental.entity.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByCustomerEmail(String email);

    List<Rental> findByCarPlateNumber(String plateNumber);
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
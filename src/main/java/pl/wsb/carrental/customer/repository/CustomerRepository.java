package pl.wsb.carrental.customer.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.carrental.customer.entity.Customer;
import pl.wsb.carrental.rental.entity.RentalStatus;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("select distinct c from Customer c join c.rentals r where r.status = :status")
    List<Customer> findCustomersWithRentalStatus(@Param("status") RentalStatus status);
}
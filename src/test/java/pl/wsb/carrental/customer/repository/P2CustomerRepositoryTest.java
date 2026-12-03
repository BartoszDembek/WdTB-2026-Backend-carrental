package pl.wsb.carrental.customer.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.carrental.customer.entity.Customer;
import pl.wsb.carrental.rental.entity.RentalStatus;

@DataJpaTest
class P2CustomerRepositoryTest {

    @Autowired
    private CustomerRepository repository;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Którzy klienci mają co najmniej jedno wypożyczenie o podanym statusie (np. ACTIVE)? Każdy klient tylko raz.")
    void klienciZWypozyczeniemOStatusieKazdyRaz() {
        List<Customer> result = repository.findCustomersWithRentalStatus(RentalStatus.ACTIVE);

        assertThat(result).extracting(Customer::getFullName)
                .containsExactlyInAnyOrder("Anna Kowalska", "Jan Nowak");
    }
}
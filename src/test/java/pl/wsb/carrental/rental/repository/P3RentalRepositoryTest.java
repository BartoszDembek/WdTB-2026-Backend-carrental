package pl.wsb.carrental.rental.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
class P3RentalRepositoryTest {

    @Autowired
    private RentalRepository repository;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Jak rozkładają się wypożyczenia między marki samochodów? Wynik: marka, liczba wypożyczeń, suma przychodu, od największej sumy.")
    void rozkladWypozyczenPoMarkach() {
        List<BrandRentalStats> result = repository.findRentalStatsByBrand();

        assertThat(result).hasSize(3);

        // Toyota: 596 + 500 = 1096 (2 wynajmy) - największa suma, więc pierwsza
        assertThat(result.get(0).getBrand()).isEqualTo("Toyota");
        assertThat(result.get(0).getRentalCount()).isEqualTo(2L);
        assertThat(result.get(0).getTotalRevenue()).isEqualByComparingTo(new BigDecimal("1096.00"));

        // BMW: 996, Ford: 556
        assertThat(result.get(1).getBrand()).isEqualTo("BMW");
        assertThat(result.get(2).getBrand()).isEqualTo("Ford");
    }
}
package pl.wsb.carrental.service_record.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.carrental.service_record.entity.ServiceRecord;

@DataJpaTest
class P1ServiceRecordRepositoryTest {

    @Autowired
    private ServiceRecordRepository repository;

    @Test
    @DisplayName("P1 Jak wygląda historia serwisowa samochodów podanej marki? Od najnowszego serwisu.")
    void historiaSerwisowaMarkiOdNajnowszego() {
        List<ServiceRecord> result = repository.findByCar_BrandOrderByServiceDateDesc("BMW");

        // w data.sql BMW ma dwa wpisy: 2026-11-10 (przegląd) i 2026-11-12 (rozrząd)
        assertThat(result).hasSize(2);
        assertThat(result).allSatisfy(s -> assertThat(s.getCar().getBrand()).isEqualTo("BMW"));
        assertThat(result.get(0).getServiceDate())
                .isAfter(result.get(1).getServiceDate());
    }
}
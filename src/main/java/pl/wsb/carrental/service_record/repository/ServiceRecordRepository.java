package pl.wsb.carrental.service_record.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.carrental.service_record.entity.ServiceRecord;

public interface ServiceRecordRepository extends JpaRepository<ServiceRecord, Long> {

    List<ServiceRecord> findByCar_BrandOrderByServiceDateDesc(String brand);
}
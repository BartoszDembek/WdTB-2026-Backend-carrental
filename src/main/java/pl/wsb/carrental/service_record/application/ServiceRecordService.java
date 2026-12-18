package pl.wsb.carrental.service_record.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.carrental.service_record.entity.ServiceRecord;
import pl.wsb.carrental.service_record.repository.ServiceRecordRepository;

// Spring utworzy jeden obiekt tej klasy i wstrzyknie go do kontrolera
@Service
// domyślnie metody tylko czytają z bazy
@Transactional(readOnly = true)
public class ServiceRecordService {

    // zależność: repozytorium z LAB 04
    private final ServiceRecordRepository serviceRecord;

    // Spring przy starcie wstrzyknie tu repozytorium
    public ServiceRecordService(ServiceRecordRepository serviceRecord) {
        this.serviceRecord = serviceRecord;
    }

//    public ServiceRecordDTO byId(Long id) {
//        return ServiceRecordDTO.from(find(id));
//    }
//
//    private ServiceRecord find(Long id) {
//        return serviceRecord.findById(id);
//    }
}
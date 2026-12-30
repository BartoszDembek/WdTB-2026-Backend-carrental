package pl.wsb.carrental.service_record.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.carrental.car.entity.Car;
import pl.wsb.carrental.car.repository.CarRepository;
import pl.wsb.carrental.service_record.entity.ServiceRecord;
import pl.wsb.carrental.service_record.repository.ServiceRecordRepository;

import java.util.List;

// Spring utworzy jeden obiekt tej klasy i wstrzyknie go do kontrolera
@Service
// domyślnie metody tylko czytają z bazy
@Transactional(readOnly = true)
public class ServiceRecordService {

    // zależność: repozytorium z LAB 04
    private final ServiceRecordRepository serviceRecord;
    private final CarRepository cars;

    // Spring przy starcie wstrzyknie tu repozytoria
    public ServiceRecordService(ServiceRecordRepository serviceRecord, CarRepository cars) {
        this.serviceRecord = serviceRecord;
        this.cars = cars;
    }

    public List<ServiceRecordDTO> all() {
        return serviceRecord.findAll().stream().map(ServiceRecordDTO::from).toList();
    }

    @Transactional
    public ServiceRecordDTO create(NewServiceRecordRequestDTO request) {
        Car car = cars.findById(request.getCarId())
                .orElseThrow(() -> new CarNotFoundException(request.getCarId()));
        ServiceRecord saved = serviceRecord.save(new ServiceRecord(
                request.getServiceDate(), request.getDescription(), request.getCost(), car));
        return ServiceRecordDTO.from(saved);
    }

//    public ServiceRecordDTO byId(Long id) {
//        return ServiceRecordDTO.from(find(id));
//    }
//
//    private ServiceRecord find(Long id) {
//        return serviceRecord.findById(id);
//    }
}

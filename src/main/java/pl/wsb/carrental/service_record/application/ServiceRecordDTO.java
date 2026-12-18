package pl.wsb.carrental.service_record.application;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import pl.wsb.carrental.service_record.entity.ServiceRecord;

import java.time.LocalDateTime;

public class ServiceRecordDTO {
    public ServiceRecordDTO() {
    }

    static ServiceRecordDTO from(ServiceRecord r) {
        return new ServiceRecordDTO();
    }
}


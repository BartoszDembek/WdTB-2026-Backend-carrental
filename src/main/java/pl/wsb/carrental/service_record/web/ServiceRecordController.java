package pl.wsb.carrental.service_record.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.carrental.service_record.application.ServiceRecordService;

// klasa obsługuje żądania HTTP, a wynik metod zamienia na JSON
@RestController
// wspólny początek adresów wszystkich metod tej klasy
@RequestMapping("/api/service_record")
public class ServiceRecordController {

    // zależność: serwis, a nie repozytorium; final, bo się nie zmienia
    private final ServiceRecordService service;

    // Spring przy starcie wstrzyknie tu gotowy obiekt serwisu
    public ServiceRecordController(ServiceRecordService service) {
        this.service = service;
    }
}
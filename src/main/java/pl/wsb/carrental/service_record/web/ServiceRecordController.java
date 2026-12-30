package pl.wsb.carrental.service_record.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.carrental.service_record.application.NewServiceRecordRequestDTO;
import pl.wsb.carrental.service_record.application.ServiceRecordDTO;
import pl.wsb.carrental.service_record.application.ServiceRecordService;

import java.net.URI;
import java.util.List;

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

    // GET /api/service_record: lista wpisów serwisowych
    @GetMapping
    public List<ServiceRecordDTO> all() {
        return service.all();
    }

    // POST /api/service_record: dodanie wpisu serwisowego, odpowiedź 201
    @PostMapping
    public ResponseEntity<ServiceRecordDTO> create(@Valid @RequestBody NewServiceRecordRequestDTO request) {
        ServiceRecordDTO saved = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }
}

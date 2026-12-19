package pl.wsb.carrental.rental.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.carrental.rental.application.RentalService;
import pl.wsb.carrental.rental.dto.BrandRentalStatsResponseDTO;
import pl.wsb.carrental.rental.dto.NewRentalRequestDTO;
import pl.wsb.carrental.rental.dto.RentalResponseDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService service;

    public RentalController(RentalService service) {
        this.service = service;
    }

    @GetMapping
    public List<RentalResponseDTO> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public RentalResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/brand-stats")
    public List<BrandRentalStatsResponseDTO> brandStats() {
        return service.brandStats();
    }

    @PostMapping
    public ResponseEntity<RentalResponseDTO> create(@Valid @RequestBody NewRentalRequestDTO request) {
        RentalResponseDTO saved = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }
}

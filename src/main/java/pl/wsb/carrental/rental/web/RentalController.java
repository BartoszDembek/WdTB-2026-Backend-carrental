package pl.wsb.carrental.rental.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.carrental.rental.application.BrandRentalStatsDTO;
import pl.wsb.carrental.rental.application.RentalDTO;
import pl.wsb.carrental.rental.application.RentalService;

import java.util.List;

@RestController
@RequestMapping("/api/rental")
public class RentalController {

    private final RentalService service;

    public RentalController(RentalService service) {
        this.service = service;
    }

    // GET /api/rental
    @GetMapping
    public List<RentalDTO> all() {
        return service.all();
    }

    // GET /api/rental/{id}
    @GetMapping("/{id}")
    public RentalDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // GET /api/rental/report/by-brand  ← raport z P3
    @GetMapping("/report/by-brand")
    public List<BrandRentalStatsDTO> statsByBrand() {
        return service.statsByBrand();
    }
}
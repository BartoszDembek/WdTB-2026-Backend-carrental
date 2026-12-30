package pl.wsb.carrental.rental.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.carrental.rental.entity.Rental;
import pl.wsb.carrental.rental.repository.RentalRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class RentalService {

    private final RentalRepository rentalRepository;

    public RentalService(RentalRepository rentalRepository) {
        this.rentalRepository = rentalRepository;
    }

    public List<RentalDTO> all() {
        return rentalRepository.findAll()
                .stream()
                .map(RentalDTO::from)
                .toList();
    }

    public RentalDTO byId(Long id) {
        Rental rental = rentalRepository.findById(id)
                .orElseThrow(() -> new RentalNotFoundException(id));
        return RentalDTO.from(rental);
    }

    public List<BrandRentalStatsDTO> statsByBrand() {
        return rentalRepository.findRentalStatsByBrand()
                .stream()
                .map(s -> new BrandRentalStatsDTO(
                        s.getBrand(),
                        s.getRentalCount(),
                        s.getTotalRevenue()))
                .toList();
    }
}
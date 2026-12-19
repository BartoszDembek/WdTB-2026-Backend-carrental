package pl.wsb.carrental.rental.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.carrental.car.entity.Car;
import pl.wsb.carrental.car.entity.CarStatus;
import pl.wsb.carrental.car.repository.CarRepository;
import pl.wsb.carrental.customer.entity.Customer;
import pl.wsb.carrental.customer.repository.CustomerRepository;
import pl.wsb.carrental.rental.dto.BrandRentalStatsResponseDTO;
import pl.wsb.carrental.rental.dto.NewRentalRequestDTO;
import pl.wsb.carrental.rental.dto.RentalResponseDTO;
import pl.wsb.carrental.rental.entity.Rental;
import pl.wsb.carrental.rental.entity.RentalStatus;
import pl.wsb.carrental.rental.repository.RentalRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class RentalService {

    private final RentalRepository rentals;
    private final CustomerRepository customers;
    private final CarRepository cars;

    public RentalService(RentalRepository rentals, CustomerRepository customers, CarRepository cars) {
        this.rentals = rentals;
        this.customers = customers;
        this.cars = cars;
    }

    public List<RentalResponseDTO> all() {
        return rentals.findAll().stream().map(RentalResponseDTO::from).toList();
    }

    public RentalResponseDTO byId(Long id) {
        return RentalResponseDTO.from(find(id));
    }

    /** Raport z pytania P3 z LAB 04: rozkład wynajmów między marki samochodów. */
    public List<BrandRentalStatsResponseDTO> brandStats() {
        return rentals.findRentalStatsByBrand().stream()
                .map(BrandRentalStatsResponseDTO::from)
                .toList();
    }

    @Transactional
    public RentalResponseDTO create(NewRentalRequestDTO request) {
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new InvalidRentalPeriodException(request.getStartDate(), request.getEndDate());
        }
        Customer customer = customers.findById(request.getCustomerId())
                .orElseThrow(() -> new RentalNotFoundException("Klient o id " + request.getCustomerId() + " nie istnieje"));
        Car car = cars.findById(request.getCarId())
                .orElseThrow(() -> new RentalNotFoundException("Samochód o id " + request.getCarId() + " nie istnieje"));
        if (!Boolean.TRUE.equals(car.getAvailable()) || car.getStatus() != CarStatus.AVAILABLE) {
            throw new CarUnavailableException(car.getPlateNumber());
        }
        String reservationNumber = "WYN-" + LocalDate.now().getYear() + "-"
                + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Rental rental = new Rental(reservationNumber, request.getStartDate(), request.getEndDate(),
                request.getPickupCity(), request.getTotalPrice(), RentalStatus.PLANNED, customer, car);
        return RentalResponseDTO.from(rentals.save(rental));
    }

    private Rental find(Long id) {
        return rentals.findById(id)
                .orElseThrow(() -> new RentalNotFoundException("Wynajem o id " + id + " nie istnieje"));
    }
}

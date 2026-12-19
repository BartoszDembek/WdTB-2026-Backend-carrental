package pl.wsb.carrental.car.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.carrental.car.entity.Car;

public interface CarRepository extends JpaRepository<Car, Long> {
}

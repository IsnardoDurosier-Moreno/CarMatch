package repository;

import model.Car;
import java.util.List;
import java.util.Optional;

public interface CarRepository {
    List<Car> findAll();
    Optional<Car> findById(String id);
}

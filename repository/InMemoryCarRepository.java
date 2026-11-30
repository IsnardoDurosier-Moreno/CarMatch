<<<<<<< HEAD
package repository;

import model.Car;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
public class InMemoryCarRepository implements CarRepository {
    private final Map<String, Car> carsById;
    public InMemoryCarRepository() {
        this(CarSeedData.createSeedCars());
    }
    public InMemoryCarRepository(List<Car> cars) {
        this.carsById = cars.stream().collect(Collectors.toMap(Car::getId, Function.identity()));
    }
    @Override
    public List<Car> findAll() {
        return List.copyOf(carsById.values());
    }
    @Override
    public Optional<Car> findById(String id) {
        return Optional.ofNullable(carsById.get(id));
    }
}
=======
package repository;

import model.Car;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
public class InMemoryCarRepository implements CarRepository {
    private final Map<String, Car> carsById;
    public InMemoryCarRepository() {
        this(CarSeedData.createSeedCars());
    }
    public InMemoryCarRepository(List<Car> cars) {
        this.carsById = cars.stream().collect(Collectors.toMap(Car::getId, Function.identity()));
    }
    @Override
    public List<Car> findAll() {
        return List.copyOf(carsById.values());
    }
    @Override
    public Optional<Car> findById(String id) {
        return Optional.ofNullable(carsById.get(id));
    }
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a

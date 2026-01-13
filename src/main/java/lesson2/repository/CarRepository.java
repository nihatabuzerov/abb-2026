package lesson2.repository;

import lesson2.model.Car;

import java.util.List;
import java.util.Optional;

public interface CarRepository {

    List<Car> getCars();

    Optional<Car> getCarById(int id);

    void saveCar(Car car);

    boolean deleteCarById(int id);

    boolean updateCar(int id, Car carDto);

}

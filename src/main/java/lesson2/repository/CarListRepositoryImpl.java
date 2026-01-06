package lesson2.repository;


import lesson2.model.Car;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CarListRepositoryImpl implements CarRepository {

    @Override
    public List<Car> getCars() {
        return List.of();
    }

    @Override
    public Optional<Car> getCarById(int id) {
        return Optional.empty();
    }

    @Override
    public void saveCar(Car car) {

    }

    @Override
    public void deleteCarById(int id) {

    }

    @Override
    public void updateCar(int id, Car carDto) {

    }
}

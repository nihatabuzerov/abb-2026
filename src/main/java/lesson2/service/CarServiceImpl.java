package lesson2.service;

import lesson2.dto.ReqCarDto;
import lesson2.dto.RespCarDto;
import lesson2.exceptions.CarNotFoundException;
import lesson2.model.Car;
import lesson2.repository.CarRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;

    public CarServiceImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public List<RespCarDto> getCars() {
        return carRepository.getCars()
                .stream()
                .map(car -> new RespCarDto(
                        car.getName(),
                        car.getColor(),
                        car.getId()
                ))
                .toList();
    }

    @Override
    public RespCarDto getCarById(int id) {

        // C - ResponseStatusException (400)
        if (id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Id must be greater than 0"
            );
        }

        // A + B üçün custom exception
        return carRepository.getCarById(id)
                .map(car -> new RespCarDto(
                        car.getName(),
                        car.getColor(),
                        car.getId()
                ))
                .orElseThrow(() -> new CarNotFoundException("Car not found with id: " + id));
    }

    @Override
    public void addCar(ReqCarDto carDto) {

        // C - ResponseStatusException (400)
        if (carDto.name() == null || carDto.name().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Car name cannot be empty"
            );
        }

        Car car = new Car();
        car.setName(carDto.name());
        car.setColor(carDto.color());
        car.setSpeed(0);
        car.setId(0);
        car.setDbCode("");

        carRepository.saveCar(car);
    }

    @Override
    public void deleteCarById(int id) {

        if (id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Id must be greater than 0"
            );
        }

        boolean deleted = carRepository.deleteCarById(id);

        if (!deleted) {
            throw new CarNotFoundException("Car not found with id: " + id);
        }
    }

    @Override
    public void updateCar(int id, ReqCarDto carDto) {

        if (id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Id must be greater than 0"
            );
        }

        Car car = new Car();
        car.setName(carDto.name());
        car.setColor(carDto.color());
        car.setSpeed(0);
        car.setId(0);
        car.setDbCode("");

        boolean updated = carRepository.updateCar(id, car);

        if (!updated) {
            throw new CarNotFoundException("Car not found with id: " + id);
        }
    }
}

package lesson2.service;

import lesson2.dto.ReqCarDto;
import lesson2.dto.RespCarDto;
import lesson2.model.Car;
import lesson2.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CarServiceImpl implements CarService{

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
        return carRepository.getCarById(id)
                .map(car -> new RespCarDto(
                        car.getName(),
                        car.getColor(),
                        car.getId()
                ))
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + id));


    }

    @Override
    public void addCar(ReqCarDto carDto) {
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
        carRepository.deleteCarById(id);
    }

    @Override
    public void updateCar(int id, ReqCarDto carDto) {
        Car car = new Car();
        car.setName(carDto.name());
        car.setColor(carDto.color());
        car.setSpeed(0);
        car.setId(0);
        car.setDbCode("");
        carRepository.updateCar(id, car);
    }
}
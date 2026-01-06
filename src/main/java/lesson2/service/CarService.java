package lesson2.service;

import lesson2.dto.ReqCarDto;
import lesson2.dto.RespCarDto;

import java.util.List;

public interface CarService {

    List<RespCarDto> getCars();

    RespCarDto getCarById(int id);

    void addCar(ReqCarDto car);

    void deleteCarById(int id);

    void updateCar(int id, ReqCarDto carDto);
}


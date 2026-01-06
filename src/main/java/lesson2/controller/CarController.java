package lesson2.controller;


import lesson2.dto.ReqCarDto;
import lesson2.dto.RespCarDto;
import lesson2.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;
    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/{car-name}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public RespCarDto getCar(@PathVariable(name = "car-name") String name,
                             @RequestParam(value = "color", required = false) String color,
                             @RequestParam Map<String, String> params

    ) {
        return null;
    }


    @GetMapping("/by-id")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public RespCarDto getCarById(
            @RequestHeader("X-Request-Id") String requestId,
            @RequestParam(value = "id") Integer id) {


        return carService.getCarById(id);
    }

    @PostMapping
    public void addCar(@RequestBody ReqCarDto reqCarDto) {

        System.out.println(reqCarDto);

        carService.addCar(reqCarDto);
    }
}

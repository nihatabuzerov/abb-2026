package lesson2.controller;

import lesson2.dto.ReqCarDto;
import lesson2.dto.RespCarDto;
import lesson2.exceptions.CarNotFoundException;
import lesson2.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    // A - Controller level exception handling
    @ExceptionHandler(CarNotFoundException.class)
    public ResponseEntity<String> handleCarNotFound(CarNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }

    @GetMapping("/{car-name}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public RespCarDto getCar(@PathVariable(name = "car-name") String name,
                             @RequestParam(value = "color", required = false) String color,
                             @RequestParam Map<String, String> params) {
        return null;
    }

    @GetMapping("/by-id")
    public RespCarDto getCarById(
            @RequestHeader("X-Request-Id") String requestId,
            @RequestParam("id") Integer id) {
        return carService.getCarById(id);
    }

    @PostMapping
    public void addCar(@RequestBody ReqCarDto reqCarDto) {
        carService.addCar(reqCarDto);
    }
}

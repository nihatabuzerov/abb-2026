package lesson2.controller;

import lesson2.service.CarPrinter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    private final CarPrinter carPrinter;

    public TestController(CarPrinter carPrinter) {
        this.carPrinter = carPrinter;
    }

    @GetMapping("/car/{name}")
    public String printCar(@PathVariable String name) {
        carPrinter.printCarInfo(name);
        return "Printed car: " + name;
    }
}

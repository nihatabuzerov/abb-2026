package lesson2.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("dev")
@Service
public class DevCarPrinter implements CarPrinter {

    @Override
    public void printCarInfo(String carName) {
        System.out.println("[DEV] Car info: " + carName);
    }
}

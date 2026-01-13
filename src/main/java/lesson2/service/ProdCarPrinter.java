package lesson2.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("prod")
@Service
public class ProdCarPrinter implements CarPrinter {

    @Override
    public void printCarInfo(String carName) {
        System.out.println("[PROD] Car info: " + carName);
    }
}

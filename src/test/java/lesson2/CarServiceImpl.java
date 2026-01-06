package lesson2;

import lesson2.dto.ReqCarDto;
import lesson2.dto.RespCarDto;
import lesson2.model.Car;
import lesson2.repository.CarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CarServiceImpl {
    static class CarServiceImplTest {

        @Mock
        private CarRepository carRepository;

        @InjectMocks
        private lesson2.service.CarServiceImpl carService;

        @BeforeEach
        void setUp() {
            MockitoAnnotations.openMocks(this);
        }

        @Test
        void testGetCars() {
            // Mock veri oluştur
            Car car1 = new Car();
            car1.setId(1);
            car1.setName("BMW");
            car1.setColor("Black");

            Car car2 = new Car();
            car2.setId(2);
            car2.setName("Audi");
            car2.setColor("Red");

            when(carRepository.getCars()).thenReturn(List.of(car1, car2));

            List<RespCarDto> cars = carService.getCars();

            assertEquals(2, cars.size());
            assertEquals("BMW", cars.get(0).name());
            assertEquals("Red", cars.get(1).color());
        }

        @Test
        void testGetCarByIdFound() {
            Car car = new Car();
            car.setId(1);
            car.setName("BMW");
            car.setColor("Black");

            when(carRepository.getCarById(1)).thenReturn(Optional.of(car));

            RespCarDto result = carService.getCarById(1);

            assertNotNull(result);
            assertEquals("BMW", result.name());
        }

        @Test
        void testGetCarByIdNotFound() {
            when(carRepository.getCarById(1)).thenReturn(Optional.empty());

            RuntimeException exception = assertThrows(RuntimeException.class, () -> carService.getCarById(1));
            assertEquals("Car not found with id: 1", exception.getMessage());
        }

        @Test
        void testAddCar() {
            ReqCarDto dto = new ReqCarDto("BMW", "Black");

            carService.addCar(dto);

            // Repository'nin saveCar metodu çağrıldı mı kontrol et
            verify(carRepository, times(1)).saveCar(any(Car.class));
        }

        @Test
        void testDeleteCarById() {
            carService.deleteCarById(1);
            verify(carRepository, times(1)).deleteCarById(1);
        }

        @Test
        void testUpdateCar() {
            ReqCarDto dto = new ReqCarDto("Audi", "Red");

            carService.updateCar(1, dto);

            verify(carRepository, times(1)).updateCar(eq(1), any(Car.class));
        }
    }
}

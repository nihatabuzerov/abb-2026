package lesson2;

import lesson2.controller.CarController;
import lesson2.dto.ReqCarDto;
import lesson2.dto.RespCarDto;
import lesson2.service.CarService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class CarControllerTest {

    private MockMvc mockMvc;

    @Mock
    private CarService carService;

    @InjectMocks
    private CarController carController;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(carController).build();
        objectMapper = new ObjectMapper();
    }



    @Test
    void testGetCarById() throws Exception {
        RespCarDto car = new RespCarDto("BMW", "Black", 1);
        when(carService.getCarById(1)).thenReturn(car);

        mockMvc.perform(get("/cars/by-id")
                        .header("X-Request-Id", "123")
                        .param("id", "1"))
                .andExpect(status().isAccepted())  // 202
                .andExpect(jsonPath("$.name").value("BMW"))
                .andExpect(jsonPath("$.color").value("Black"))
                .andExpect(jsonPath("$.id").value(1));

        verify(carService, times(1)).getCarById(1);
    }

    @Test
    void testAddCar() throws Exception {
        ReqCarDto reqCarDto = new ReqCarDto("Audi", "Red");

        mockMvc.perform(post("/cars")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(reqCarDto)))
                .andExpect(status().isOk());  // POST status kodu 200 olarak bırakıldı

        verify(carService, times(1)).addCar(any(ReqCarDto.class));
    }

    @Test
    void testGetCarWithParams() throws Exception {
        // Şu an controller null dönüyor, bu yüzden sadece status kontrolü
        mockMvc.perform(get("/cars/BMW")
                        .param("color", "Black")
                        .param("extra", "param"))
                .andExpect(status().isAccepted()); // 202
    }
}
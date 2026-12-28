package cat.itacademy.s04.s02.n03.order.controller;

import cat.itacademy.s04.s02.n03.order.model.FruitOrder;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderRequest;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderResponse;
import cat.itacademy.s04.s02.n03.order.repository.OrderRepository;
import cat.itacademy.s04.s02.n03.order.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OrderRepository orderRepository;

    @MockitoBean
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderRepository.deleteAll();
    }

    @Test
    void shouldSaveOrder() throws Exception {
        String json = """
                {"clientName": "Ale", "deliveryDate": "2028-01-01", "items":
                [{"fruitId": "1", "fruitName": "Apple", "weightInKilos": "1"}]}
               """;

        OrderResponse response = new OrderResponse("abc123", "Ale",
                LocalDate.of(2028, 1, 1), List.of(new FruitOrder(1L, "Apple", 5)));

        when(orderService.save(any(OrderRequest.class))).thenReturn(response);

        mockMvc.perform(post("/mongo/order")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.clientName").value("Ale"));
    }

}
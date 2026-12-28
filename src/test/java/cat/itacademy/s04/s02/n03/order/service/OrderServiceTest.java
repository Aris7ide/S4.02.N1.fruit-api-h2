package cat.itacademy.s04.s02.n03.order.service;

import cat.itacademy.s04.s02.n01.fruit.exceptions.FruitNotFoundException;
import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import cat.itacademy.s04.s02.n02.provider.model.Provider;
import cat.itacademy.s04.s02.n03.order.exceptions.DateNotValid;
import cat.itacademy.s04.s02.n03.order.model.FruitOrder;
import cat.itacademy.s04.s02.n03.order.model.Order;
import cat.itacademy.s04.s02.n03.order.model.dto.FruitOrderRequest;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderMapper;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderRequest;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderResponse;
import cat.itacademy.s04.s02.n03.order.repository.OrderRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    OrderRepository orderRepository;

    @Mock
    FruitRepository fruitRepository;

    @Spy
    OrderMapper orderMapper = new OrderMapper();

    @InjectMocks
    OrderService orderService;

    OrderRequest orderRequest;
    Fruit fruit;
    FruitOrderRequest fruitOrderRequest;
    List<FruitOrderRequest> fruitOrdersRequest;

    @BeforeEach
    void setUp() {
        fruit = new Fruit("Apple",23, new Provider());

        fruitOrderRequest = new FruitOrderRequest(1L,12);
        fruitOrdersRequest = List.of(fruitOrderRequest);

        orderRequest = new OrderRequest("Angelo", LocalDate.now().plusDays(2) , fruitOrdersRequest);
    }

    @Test
    void shouldSaveOrder() {
        when(fruitRepository.findById(1L)).thenReturn(Optional.of(fruit));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        OrderResponse result = orderService.save(orderRequest);

        assertEquals(result.clientName(),orderRequest.clientName());
    }

    @Test
    void shouldLaunchExceptionWhenFruitNotFound() {
        when(fruitRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(FruitNotFoundException.class, () ->  orderService.save(orderRequest));
    }

    @Test
    void shouldLaunchExceptionWhenDateNotValid() {
        OrderRequest wrongOrder = new OrderRequest("Angelo", LocalDate.now(), fruitOrdersRequest);

        assertThrows(DateNotValid.class, () -> orderService.save(wrongOrder));

        verify(orderRepository, never()).save(any());
    }

    @Test
    void shouldReturnAllOrders() {
        Order first = new Order("Angelo", LocalDate.now().plusDays(2),
                List.of(new FruitOrder(1L, "Apple", 5)));
        Order second = new Order("Ale", LocalDate.now().plusDays(3),
                List.of(new FruitOrder(2L, "Banana", 8)));
        when(orderRepository.findAll()).thenReturn(List.of(first, second));

        List<OrderResponse> result = orderService.findAll();

        assertEquals(2, result.size());
        assertEquals("Angelo", result.get(0).clientName());
        assertEquals("Ale", result.get(1).clientName());
    }

    @Test
    void shouldReturnEmptyListWhenThereAreNoOrders() {
        when(orderRepository.findAll()).thenReturn(List.of());

        assertTrue(orderService.findAll().isEmpty());
    }
}
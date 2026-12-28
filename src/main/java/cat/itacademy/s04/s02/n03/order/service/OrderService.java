package cat.itacademy.s04.s02.n03.order.service;

import cat.itacademy.s04.s02.n01.fruit.exceptions.FruitNotFoundException;
import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import cat.itacademy.s04.s02.n03.order.exceptions.DateNotValid;
import cat.itacademy.s04.s02.n03.order.model.FruitOrder;
import cat.itacademy.s04.s02.n03.order.model.Order;
import cat.itacademy.s04.s02.n03.order.model.dto.FruitOrderRequest;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderMapper;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderRequest;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderResponse;
import cat.itacademy.s04.s02.n03.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {
    private final FruitRepository fruitRepository;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderService(FruitRepository fruitRepository, OrderRepository orderRepository, OrderMapper orderMapper) {
        this.fruitRepository = fruitRepository;
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
    }

    public OrderResponse save(OrderRequest orderRequest) {

        if (orderRequest.deliveryDate().isBefore(LocalDate.now().plusDays(1))) {
            throw new DateNotValid("Order delivery date cannot be before than 24 hours from now");
        }

        Order order = new Order(
                orderRequest.clientName(),
                orderRequest.deliveryDate(),
                orderRequest.items().stream().map(this::findById).toList()
        );

        Order saved = orderRepository.save(order);

        return orderMapper.toResponse(saved);
    }

    public List<OrderResponse> findAll() {
        return orderRepository.findAll().stream().map(orderMapper::toResponse).toList();
    }

    private FruitOrder findById(FruitOrderRequest request) {
        Fruit fruit = fruitRepository.findById(request.fruitId())
                .orElseThrow(() -> new FruitNotFoundException(request.fruitId()));

        return orderMapper.toFruitOrder(fruit);
    }
}

package cat.itacademy.s04.s02.n03.order.service;

import cat.itacademy.s04.s02.n01.fruit.exceptions.FruitNotFoundException;
import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import cat.itacademy.s04.s02.n03.order.exceptions.DateNotValid;
import cat.itacademy.s04.s02.n03.order.model.FruitOrder;
import cat.itacademy.s04.s02.n03.order.model.Order;
import cat.itacademy.s04.s02.n03.order.model.dto.FruitOrderRequest;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderRequest;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderResponse;
import cat.itacademy.s04.s02.n03.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class OrderService {
    private final FruitRepository fruitRepository;
    private OrderRepository orderRepository;

    public OrderService(FruitRepository fruitRepository, OrderRepository orderRepository) {
        this.fruitRepository = fruitRepository;
        this.orderRepository = orderRepository;
    }

    public OrderResponse save(OrderRequest orderRequest) {

        if (orderRequest.deliveryDate().isBefore(LocalDate.now().plusDays(1))) {
            throw new DateNotValid("Order delivery date cannot be before than 24 hours from now");
        }

        Order order = new Order(
                orderRequest.clientName(),
                orderRequest.deliveryDate(),
                orderRequest.items().stream().map(this::toFruitOrder).toList()
        );

        Order saved = orderRepository.save(order);

        return toResponse(saved);
    }

    private FruitOrder toFruitOrder(FruitOrderRequest request) {
        Fruit fruit = fruitRepository.findById(request.fruitId())
                .orElseThrow(() -> new FruitNotFoundException(request.fruitId()));

        return new FruitOrder(fruit.getId(), fruit.getName(), request.weightInKilos());
    }

    private OrderResponse toResponse(Order order) {
        return new OrderResponse(order.getId(),order.getClientName(),order.getDeliveryDate(),order.getItems());
    }
}

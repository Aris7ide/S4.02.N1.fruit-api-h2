package cat.itacademy.s04.s02.n03.order.service;

import cat.itacademy.s04.s02.n01.fruit.exceptions.FruitNotFoundException;
import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import cat.itacademy.s04.s02.n03.order.model.FruitOrder;
import cat.itacademy.s04.s02.n03.order.model.dto.FruitOrderRequest;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderRequest;
import cat.itacademy.s04.s02.n03.order.model.dto.OrderResponse;
import cat.itacademy.s04.s02.n03.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final FruitRepository fruitRepository;
    private OrderRepository orderRepository;

    public OrderService(FruitRepository fruitRepository, OrderRepository orderRepository) {
        this.fruitRepository = fruitRepository;
        this.orderRepository = orderRepository;
    }

    public OrderResponse save(OrderRequest orderRequest) {
        return null; //todo HERE
    }

    private FruitOrder toFruitOrder(FruitOrderRequest request) {
        Fruit fruit = fruitRepository.findById(request.fruitId())
                .orElseThrow(() -> new FruitNotFoundException(request.fruitId()));

        return new FruitOrder(fruit.getId(), fruit.getName(), request.weightInKilos());
    }
}

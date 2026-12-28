package cat.itacademy.s04.s02.n03.order.model.dto;

import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n03.order.model.FruitOrder;
import cat.itacademy.s04.s02.n03.order.model.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderMapper {

    public OrderResponse toResponse(Order order) {
        return new OrderResponse(order.getId(),order.getClientName(),order.getDeliveryDate(),order.getItems());
    }

    public FruitOrder toFruitOrder(Fruit fruit) {
        return new FruitOrder(fruit.getId(), fruit.getName(), fruit.getWeightInKilos());
    }
}

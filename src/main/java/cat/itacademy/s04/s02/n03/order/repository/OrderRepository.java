package cat.itacademy.s04.s02.n03.order.repository;

import cat.itacademy.s04.s02.n03.order.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order, String> {
}

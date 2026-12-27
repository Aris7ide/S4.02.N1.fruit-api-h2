package cat.itacademy.s04.s02.n03.order.model.dto;

import cat.itacademy.s04.s02.n03.order.model.FruitOrder;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(String id, String clientName, LocalDate deliveryDate, List<FruitOrder> items) {
}

package cat.itacademy.s04.s02.n03.order.model.dto;

import jakarta.validation.constraints.Positive;

public record FruitOrderRequest(@Positive long fruitId, @Positive int weightInKilos) {
}

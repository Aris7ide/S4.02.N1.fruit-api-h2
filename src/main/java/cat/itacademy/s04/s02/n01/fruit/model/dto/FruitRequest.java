package cat.itacademy.s04.s02.n01.fruit.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record FruitRequest(@NotBlank String name,@Positive int weightInKilos) {
}

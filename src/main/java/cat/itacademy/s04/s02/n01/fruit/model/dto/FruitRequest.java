package cat.itacademy.s04.s02.n01.fruit.model.dto;

import cat.itacademy.s04.s02.n02.provider.model.Provider;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record FruitRequest(@NotBlank String name,@Positive int weightInKilos,@NotNull int providerId) {
}

package cat.itacademy.s04.s02.n01.fruit.model.dto;

import cat.itacademy.s04.s02.n02.provider.model.Provider;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderSummary;

public record FruitResponse(Long id, String name, int weightInKilos, ProviderSummary summary) {
}

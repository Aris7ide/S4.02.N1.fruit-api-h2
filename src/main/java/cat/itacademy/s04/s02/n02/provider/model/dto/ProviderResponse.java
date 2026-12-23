package cat.itacademy.s04.s02.n02.provider.model.dto;

import cat.itacademy.s04.s02.n01.fruit.model.Fruit;

import java.util.List;

public record ProviderResponse(int id, String name, String country, List<Fruit> fruits) {
}

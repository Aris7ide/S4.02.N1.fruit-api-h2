package cat.itacademy.s04.s02.n01.fruit.model.dto;

import cat.itacademy.s04.s02.n01.fruit.exceptions.FruitNotFoundException;
import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n02.provider.model.Provider;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderSummary;
import cat.itacademy.s04.s02.n02.provider.repository.ProviderRepository;
import org.springframework.stereotype.Service;

@Service
public class FruitMapper {
    private ProviderRepository providerRepository;

    public FruitMapper(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    public FruitResponse toResponse(Fruit fruit) {
        Provider provider = fruit.getProvider();
        ProviderSummary summary = new ProviderSummary(provider.getId(), provider.getName(), provider.getCountry(),  provider.getFruits().size());
        return new FruitResponse(fruit.getId(), fruit.getName(), fruit.getWeightInKilos(),  summary);
    }

    public Fruit toEntity(FruitRequest request, Provider provider) {
        Fruit fruit = new Fruit();
        fruit.setName(request.name());
        fruit.setWeightInKilos(request.weightInKilos());
        fruit.setProvider(provider);

        return fruit;
    }
}

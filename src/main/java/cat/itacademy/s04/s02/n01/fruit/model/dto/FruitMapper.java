package cat.itacademy.s04.s02.n01.fruit.model.dto;

import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import org.springframework.stereotype.Service;

@Service
public class FruitMapper {

    public FruitResponse toResponse(Fruit fruit) {
        return new FruitResponse(fruit.getId(), fruit.getName(), fruit.getWeightInKilos(),  fruit.getProvider());
    }

    public Fruit toEntity(FruitRequest request){
        Fruit fruit = new Fruit();
        fruit.setName(request.name());
        fruit.setWeightInKilos(request.weightInKilos());
        fruit.setProvider(request.provider());

        return fruit;
    }
}

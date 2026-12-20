package cat.itacademy.s04.s02.n01.fruit.service;

import cat.itacademy.s04.s02.n01.fruit.exceptions.FruitNotFoundException;
import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitRequest;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitResponse;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FruitService {
    private final FruitRepository fruitRepository;

    public FruitService(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }

    public FruitResponse save(FruitRequest fruitRequest) {
        Fruit fruit = new Fruit();
        fruit.setName(fruitRequest.name());
        fruit.setWeightInKilos(fruitRequest.weightInKilos());

        return toResponse(fruitRepository.save(fruit));
    }

    private FruitResponse toResponse(Fruit fruit) {
        return new FruitResponse(fruit.getId(), fruit.getName(), fruit.getWeightInKilos());
    }

    public List<FruitResponse> getAll() {
        List<Fruit> fruits = fruitRepository.findAll();
        return fruits.stream().map(this::toResponse).toList();
    }

    public Optional<FruitResponse> getFruitById(long id) {
        return null; //todo problem
    }

    public List<Fruit> getFruitByName(String name) {
        return fruitRepository.findByNameIgnoreCase(name);
    }

    public Fruit update(Fruit fruit, long id) {
        Fruit fruitFound = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException(id));

        fruitFound.setName(fruit.getName());
        fruitFound.setWeightInKilos(fruit.getWeightInKilos());

        return fruitRepository.save(fruitFound);
    }

    public void deleteFruit(long id) {
        fruitRepository.deleteById(id);
    }

    public void deleteAll() {
        fruitRepository.deleteAll();
    }

}

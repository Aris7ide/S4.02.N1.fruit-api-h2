package cat.itacademy.s04.s02.n01.fruit.service;

import cat.itacademy.s04.s02.n01.fruit.exceptions.FruitNotFoundException;
import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitMapper;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitRequest;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitResponse;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FruitService {
    private final FruitRepository fruitRepository;
    private final FruitMapper fruitMapper;

    public FruitService(FruitRepository fruitRepository, FruitMapper fruitMapper) {
        this.fruitRepository = fruitRepository;
        this.fruitMapper = fruitMapper;
    }

    public FruitResponse save(FruitRequest fruitRequest) {
        return fruitMapper.toResponse(fruitRepository.save(fruitMapper.toEntity(fruitRequest)));
    }

    public List<FruitResponse> getAll() {
        List<Fruit> fruits = fruitRepository.findAll();
        return fruits.stream().map(fruitMapper::toResponse).toList();
    }

    public Optional<FruitResponse> getFruitById(long id) {
        Optional<Fruit> fruits = Optional.ofNullable(fruitRepository.findById(id).orElseThrow(() -> new FruitNotFoundException(id)));
        return fruits.stream().map(fruitMapper::toResponse).findFirst();
    }

    public List<FruitResponse> getFruitByName(String name) {
        List<Fruit> fruits = fruitRepository.findByNameIgnoreCase(name);
        return fruits.stream().map(fruitMapper::toResponse).toList();
    }

    public FruitResponse update(FruitRequest fruit, long id) {
        Fruit fruitFound = fruitRepository.findById(id).stream().findFirst()
                .orElseThrow(() -> new FruitNotFoundException(id));
        fruitFound.setName(fruit.name());
        fruitFound.setWeightInKilos(fruit.weightInKilos());

        return fruitMapper.toResponse(fruitRepository.save(fruitFound));
    }

    public void deleteFruit(long id) {
        fruitRepository.deleteById(id);
    }

    public void deleteAll() {
        fruitRepository.deleteAll();
    }

}

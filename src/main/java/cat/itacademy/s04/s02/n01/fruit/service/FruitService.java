package cat.itacademy.s04.s02.n01.fruit.service;

import cat.itacademy.s04.s02.n01.fruit.exceptions.FruitNotFoundException;
import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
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

    public Fruit save(Fruit fruit) {
        return fruitRepository.save(fruit);
    }

    public List<Fruit> getAll() {
        return fruitRepository.findAll();
    }

    public Optional<Fruit> getFruitById(long id) {
        return fruitRepository.findById(id);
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

package cat.itacademy.s04.s02.n01.fruit.controller;

import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitRequest;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitResponse;
import cat.itacademy.s04.s02.n01.fruit.service.FruitService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
class FruitController {

    private final FruitService service;

    public FruitController(FruitService service) {
        this.service = service;
    }

    @GetMapping("/fruit")
    public List<FruitResponse> getAllFruits() {
        return service.getAll();
    }

    @PostMapping("/fruit")
    @ResponseStatus(HttpStatus.CREATED)
    public FruitResponse createFruit(@Valid @RequestBody FruitRequest fruit){
        return service.save(fruit);
    }

    @GetMapping("/fruit/{id}")
    public Optional<FruitResponse> getFruitById(@PathVariable long id){
        return service.getFruitById(id);
    }

    @GetMapping("/fruit/search")
    public List<FruitResponse> getFruitByName(@RequestParam String name){
        return service.getFruitByName(name);
    }

    @GetMapping("/fruit/filter")
    public List<FruitResponse> getFruitsByProvider(@RequestParam int providerId) {
        return service.filterFruitByProviderId(providerId);
    }

    @PostMapping("/fruit/{id}")
    public FruitResponse updateFruit(@PathVariable long id,@Valid @RequestBody FruitRequest fruit) {
        return service.update(fruit, id);
    }

    @DeleteMapping("/fruit/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFruit(@PathVariable long id) {
        service.deleteFruit(id);
    }

    @DeleteMapping("/fruit")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAllFruits() {
        service.deleteAll();
    }

}

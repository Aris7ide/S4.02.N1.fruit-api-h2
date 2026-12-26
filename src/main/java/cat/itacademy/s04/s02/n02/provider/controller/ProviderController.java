package cat.itacademy.s04.s02.n02.provider.controller;

import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderRequest;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderResponse;
import cat.itacademy.s04.s02.n02.provider.repository.ProviderRepository;
import cat.itacademy.s04.s02.n02.provider.service.ProviderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/provider")
public class ProviderController {

    private final ProviderService providerService;

    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProviderResponse save(@Valid @RequestBody ProviderRequest providerRequest){
        return providerService.save(providerRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProviderResponse> getAll(){
        return providerService.getAll(); //todo creates a loop with fruits
    }

    @PutMapping("/{id}")
    public ProviderResponse update(@Valid @RequestBody ProviderRequest providerRequest, @PathVariable int id){
        return providerService.updateProvider(providerRequest, id); //todo not updating
    }

    @GetMapping("/{id}")
    public ProviderResponse getById(@PathVariable int id){
        return providerService.getById(id); //todo not launching 404 not found
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable int id){
        providerService.deleteProvider(id);
    }
}

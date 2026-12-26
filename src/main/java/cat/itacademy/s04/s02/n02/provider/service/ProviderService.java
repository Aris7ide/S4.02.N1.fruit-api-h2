package cat.itacademy.s04.s02.n02.provider.service;

import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import cat.itacademy.s04.s02.n02.provider.exceptions.ProvNotEmpty;
import cat.itacademy.s04.s02.n02.provider.exceptions.ProvNotFoundException;
import cat.itacademy.s04.s02.n02.provider.model.Provider;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderMapper;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderRequest;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderResponse;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderSummary;
import cat.itacademy.s04.s02.n02.provider.repository.ProviderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProviderService {

    private ProviderRepository providerRepository;
    private ProviderMapper providerMapper;
    private FruitRepository fruitRepository;

    public ProviderService(ProviderRepository providerRepository, ProviderMapper providerMapper, FruitRepository fruitRepository) {
        this.providerRepository = providerRepository;
        this.providerMapper = providerMapper;
        this.fruitRepository = fruitRepository;
    }

    public ProviderSummary save(ProviderRequest providerRequest) {
        return providerMapper.toSummary(providerRepository.save(providerMapper.toEntity(providerRequest)));
    }

    public List<ProviderSummary> getAll() {
        return providerRepository.findAll().stream().map(providerMapper::toSummary).toList();
    }

    public ProviderResponse getById(int id) {
        Provider found =  providerRepository.findById(id)
                .orElseThrow(() -> new ProvNotFoundException(id));

        return providerMapper.toResponse(found);
    }

    public ProviderResponse updateProvider(ProviderRequest providerRequest, int providerId) {
        Provider providerFound = providerRepository.findById(providerId)
                .orElseThrow(() -> new ProvNotFoundException(providerId));

        providerFound.setName(providerRequest.name());
        providerFound.setCountry(providerRequest.country());

        return providerMapper.toResponse(providerRepository.save(providerFound));
    }

    public void deleteProvider(int providerId) {
        if (providerRepository.findById(providerId).isEmpty()) {
            throw new ProvNotFoundException(providerId);
        } if (!fruitRepository.findByProviderId(providerId).isEmpty()) {
            throw new ProvNotEmpty(providerId);
        } else providerRepository.deleteById(providerId);
    }
}

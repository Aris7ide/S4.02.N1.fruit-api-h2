package cat.itacademy.s04.s02.n02.provider.service;

import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderMapper;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderRequest;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderResponse;
import cat.itacademy.s04.s02.n02.provider.repository.ProviderRepository;
import org.springframework.stereotype.Service;

@Service
public class ProviderService {

    private ProviderRepository providerRepository;
    private ProviderMapper providerMapper;

    public ProviderService(ProviderRepository providerRepository, ProviderMapper providerMapper) {
        this.providerRepository = providerRepository;
        this.providerMapper = providerMapper;
    }

    public ProviderResponse save(ProviderRequest providerRequest) {
        return providerMapper.toResponse(providerRepository.save(providerMapper.toEntity(providerRequest)));
    }
}

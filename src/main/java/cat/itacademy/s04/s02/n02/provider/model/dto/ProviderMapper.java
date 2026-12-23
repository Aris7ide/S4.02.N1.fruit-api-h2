package cat.itacademy.s04.s02.n02.provider.model.dto;

import cat.itacademy.s04.s02.n02.provider.model.Provider;

public class ProviderMapper {

    public ProviderResponse toResponse(Provider provider) {
        return new ProviderResponse(provider.getId(), provider.getName(), provider.getFruits());
    }

    public Provider toEntity(ProviderRequest providerRequest) {
        return new Provider(providerRequest.name());
    }
}

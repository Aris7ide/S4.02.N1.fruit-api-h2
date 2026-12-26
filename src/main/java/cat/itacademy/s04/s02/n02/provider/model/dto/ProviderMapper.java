package cat.itacademy.s04.s02.n02.provider.model.dto;

import cat.itacademy.s04.s02.n02.provider.model.Provider;
import org.springframework.stereotype.Component;

@Component
public class ProviderMapper {

    public ProviderResponse toResponse(Provider provider) {
        return new ProviderResponse(provider.getId(), provider.getName(), provider.getCountry(), provider.getFruits());
    }

    public ProviderSummary toSummary(Provider provider) {
        return new ProviderSummary(provider.getId(), provider.getName(), provider.getCountry(),  provider.getFruits().size());
    }

    public Provider toEntity(ProviderRequest providerRequest) {
        return new Provider(providerRequest.name(), providerRequest.country());
    }
}

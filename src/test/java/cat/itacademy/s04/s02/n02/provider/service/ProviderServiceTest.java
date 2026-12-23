package cat.itacademy.s04.s02.n02.provider.service;

import cat.itacademy.s04.s02.n02.provider.model.Provider;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderMapper;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderRequest;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderResponse;
import cat.itacademy.s04.s02.n02.provider.repository.ProviderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProviderServiceTest {

    @Mock
    private ProviderRepository providerRepository;

    @Spy
    private ProviderMapper providerMapper;

    @InjectMocks
    private ProviderService providerService;

    private Provider lagranja;
    private Provider brian;
    private ProviderRequest lagranjaRequest;
    private ProviderRequest brianRequest;

    @BeforeEach
    void setUp() {
        lagranja = new Provider("La granja", "Spain");
        brian = new Provider("Brian", "UK");
        lagranjaRequest = new ProviderRequest("La granja", "Spain");
        brianRequest = new ProviderRequest("Brian", "UK");

    }

    @Test
    void shouldSaveProvider() {
        when(providerRepository.save(any(Provider.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ProviderResponse result = providerService.save(lagranjaRequest);

        assertEquals("La granja", result.name());
        assertEquals(0, result.fruits().size());
        verify(providerRepository).save(any(Provider.class));
    }


}
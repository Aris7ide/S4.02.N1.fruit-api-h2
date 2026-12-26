package cat.itacademy.s04.s02.n02.provider.service;

import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import cat.itacademy.s04.s02.n02.provider.exceptions.ProvNotEmpty;
import cat.itacademy.s04.s02.n02.provider.exceptions.ProvNotFoundException;
import cat.itacademy.s04.s02.n02.provider.model.Provider;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderMapper;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderRequest;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderResponse;
import cat.itacademy.s04.s02.n02.provider.model.dto.ProviderSummary;
import cat.itacademy.s04.s02.n02.provider.repository.ProviderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProviderServiceTest {

    @Mock
    private ProviderRepository providerRepository;

    @Mock
    private FruitRepository fruitRepository;

    @Spy
    private ProviderMapper providerMapper;

    @InjectMocks
    private ProviderService providerService;

    private Provider lagranja;
    private Provider brian;
    private ProviderRequest lagranjaRequest;
    private ProviderRequest brianRequest;
    private Fruit banana;
    private Fruit apple;

    @BeforeEach
    void setUp() {
        lagranja = new Provider("La granja", "Spain");
        brian = new Provider("Brian", "UK");
        lagranjaRequest = new ProviderRequest("La granja", "Spain");
        brianRequest = new ProviderRequest("Brian", "UK");
        banana = new Fruit();
        apple = new Fruit();


    }

    @Test
    void shouldSaveProvider() {
        when(providerRepository.save(any(Provider.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ProviderSummary result = providerService.save(lagranjaRequest);

        assertEquals("La granja", result.name());
        assertEquals("Spain", result.country());
        verify(providerRepository).save(any(Provider.class));
    }

    @Test
    void shouldGetAllProviders() {
        when(providerRepository.findAll()).thenReturn(List.of(lagranja, brian));

        List<ProviderSummary> result = providerService.getAll();

        assertEquals(2, result.size());
        assertEquals("Brian", result.get(1).name());
    }

    @Test
    void shouldGetEmptyList() {
        when(providerRepository.findAll()).thenReturn(List.of());

        List<ProviderSummary> result = providerService.getAll();

        assertEquals(0, result.size());
    }

    @Test
    void shouldUpdateProvider() {
        when(providerRepository.findById(1)).thenReturn(Optional.of(lagranja));
        when(providerRepository.save(lagranja)).thenReturn(lagranja);

        ProviderResponse result = providerService.updateProvider(lagranjaRequest,1);

        assertEquals("La granja", result.name());
        assertEquals("Spain", result.country());
    }

    @Test
    void shouldLaunchExceptionWhenProviderNotFound() {
        when(providerRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ProvNotFoundException.class, () -> providerService.updateProvider(lagranjaRequest,1));
    }

    @Test
    void shouldDeleteProviderById() {
        when(fruitRepository.findByProviderId(1)).thenReturn(List.of());
        when(providerRepository.findById(1)).thenReturn(Optional.of(lagranja));

        assertDoesNotThrow(() -> providerService.deleteProvider(1));

        verify(providerRepository).deleteById(1);
    }

    @Test
    void shouldNotDeleteProviderByIdWhenHasFruits() {
        when(fruitRepository.findByProviderId(1)).thenReturn(List.of(banana, apple));
        when(providerRepository.findById(1)).thenReturn(Optional.of(lagranja));

        assertThrows(ProvNotEmpty.class, () -> providerService.deleteProvider(1));

        verify(providerRepository, never()).deleteById(1);
    }

    @Test
    void shouldLaunchExceptionWhenProviderNotFoundInDelete() {
        when(providerRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ProvNotFoundException.class, () -> providerService.deleteProvider(1));

        verify(providerRepository, never()).deleteById(1);
    }


}
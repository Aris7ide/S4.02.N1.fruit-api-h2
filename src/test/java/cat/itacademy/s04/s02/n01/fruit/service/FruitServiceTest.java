package cat.itacademy.s04.s02.n01.fruit.service;

import cat.itacademy.s04.s02.n01.fruit.exceptions.FruitNotFoundException;
import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n02.provider.exceptions.ProvNotFoundException;
import cat.itacademy.s04.s02.n02.provider.model.Provider;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitMapper;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitRequest;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitResponse;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import cat.itacademy.s04.s02.n02.provider.repository.ProviderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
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
class FruitServiceTest {

    @Mock
    private FruitRepository fruitRepository;

    @Mock
    private ProviderRepository providerRepository;

    @Spy
    private FruitMapper fruitMapper = new FruitMapper(providerRepository);

    @InjectMocks
    private FruitService fruitService;

    private Fruit apple;
    private Fruit banana;
    private Provider provider;
    private FruitRequest appleRequest;
    private FruitRequest bananaRequest;

    @BeforeEach
    void setUp() {
        provider = new Provider("La Granja","UK");
        apple = new Fruit("Apple",23,  provider);
        banana = new Fruit("Banana",45,  provider);
        appleRequest = new FruitRequest("Apple", 23, 1);
        bananaRequest = new FruitRequest("Banana", 45, 1);
    }

    @Test
    @DisplayName("Should save a fruit")
    void shouldSaveFruit() {
        when(providerRepository.findById(1)).thenReturn(Optional.of(provider));
        when(fruitRepository.save(any(Fruit.class))).thenAnswer(invocation -> invocation.getArgument(0));

        FruitResponse result = fruitService.save(appleRequest);

        assertEquals("Apple", result.name());
        assertEquals(23,result.weightInKilos());
        verify(fruitRepository).save(any(Fruit.class));
    }

    @Test
    @DisplayName("Should give 404 not found when provider does not exist")
    void shouldLaunchExceptionWhenProviderNotFound() {
        when(providerRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ProvNotFoundException.class, () -> fruitService.save(appleRequest));
    }

    @Test
    @DisplayName("Should get all the fruit")
    void shouldGetAllTheFruitsInMemory() {
        when(fruitRepository.findAll()).thenReturn(List.of(apple, banana));

        List<FruitResponse> fruits = fruitService.getAll();

        assertEquals(2, fruits.size());
        assertEquals("Banana", fruits.get(1).name());
        assertEquals("Apple", fruits.get(0).name());
    }

    @Test
    @DisplayName("If no fruit is saved should get an empty list")
    void shouldGetAnEmptyListOfFruits() {
        when(fruitRepository.findAll()).thenReturn(List.of());

        List<FruitResponse> fruits = fruitService.getAll();

        assertEquals(0, fruits.size());
        verify(fruitRepository).findAll();
    }

    @Test
    @DisplayName("Should get a fruit by ID")
    void shouldGetFruitById() {
        when(fruitRepository.findById(1L)).thenReturn(Optional.of(apple));

        Optional<FruitResponse> result = fruitService.getFruitById(1L);

        assertTrue(result.isPresent());
        assertEquals("Apple", result.get().name());
    }

    @Test
    @DisplayName("Should launch exception when fruit not found by ID")
    void shouldGetFruitNotFound() {
        long missingId = 999L;
        when(fruitRepository.findById(missingId)).thenReturn(Optional.empty());

        FruitNotFoundException ex = assertThrows(FruitNotFoundException.class, () -> fruitService.getFruitById(missingId));
        assertEquals("No such fruit with id " + missingId, ex.getMessage());
    }

    @Test
    @DisplayName("Should find fruit by name")
    void shouldGetFruitByName() {
        when(fruitRepository.findByNameIgnoreCase("Apple")).thenReturn(List.of(apple));

        List<FruitResponse> fruits = fruitService.getFruitByName("Apple");

        assertEquals(1, fruits.size());
        assertEquals("Apple", fruits.getFirst().name());
    }

    @Test
    @DisplayName("Should give empty list when not found by name")
    void shouldGetEmptyListWhenNameNotFound() {
        when(fruitRepository.findByNameIgnoreCase("Lotus")).thenReturn(List.of());

        List<FruitResponse> fruits = fruitService.getFruitByName("Lotus");

        assertEquals(0, fruits.size());
        verify(fruitRepository).findByNameIgnoreCase("Lotus");
    }

    @Test
    @DisplayName("Should filter fruit by provider")
    void shouldFilterFruitByProvider() {
        when(providerRepository.existsById(1)).thenReturn(true);
        when(fruitRepository.findByProviderId(1)).thenReturn(List.of(apple, banana));

        List<FruitResponse> result = fruitService.filterFruitByProviderId(1);

        assertEquals(2, result.size());
        assertEquals("Apple", result.get(0).name());
        assertEquals(45, result.get(1).weightInKilos());
        verify(fruitRepository).findByProviderId(1);
    }

    @Test
    @DisplayName("Should launch exception when Provider does not exist when filter by Provider")
    void shouldLaunch404WhenProviderNotFound() {
        when(providerRepository.existsById(3)).thenReturn(false);

        assertThrows(ProvNotFoundException.class, () -> fruitService.filterFruitByProviderId(3));

        verify(fruitRepository, never()).findByProviderId(3);
    }

    @Test
    @DisplayName("Should update existent fruit")
    void shouldUpdateExistentFruit() {
        FruitRequest fruitUpdateRequest = new FruitRequest("Lotus", 23, provider.getId());

        when(fruitRepository.findById(1L)).thenReturn(Optional.of(apple));
        when(fruitRepository.save(apple)).thenReturn(apple);

        FruitResponse result = fruitService.update(fruitUpdateRequest, 1L);

        assertEquals("Lotus", result.name());
        verify(fruitRepository).save(apple);
    }

    @Test
    @DisplayName("Should launch not found when fruit not found in update")
    void shouldLaunchNotFoundWhenFruitNotFound() {
        when(fruitRepository.findById(12L)).thenReturn(Optional.empty());

        assertThrows(FruitNotFoundException.class, () -> fruitService.update(new FruitRequest("Lotus",45, provider.getId()), 12L));
    }

    @Test
    @DisplayName("Should delete one fruit")
    void shouldDeleteOneFruit() {
        fruitService.deleteFruit(1L);

        verify(fruitRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Should delete all fruits")
    void shouldDeleteAllFruits() {
        fruitService.deleteAll();
        verify(fruitRepository).deleteAll();
    }
}
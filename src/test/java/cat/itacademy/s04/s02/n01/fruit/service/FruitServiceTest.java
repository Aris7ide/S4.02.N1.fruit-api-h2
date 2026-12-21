package cat.itacademy.s04.s02.n01.fruit.service;

import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitMapper;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitRequest;
import cat.itacademy.s04.s02.n01.fruit.model.dto.FruitResponse;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FruitServiceTest {

    @Mock
    private FruitRepository fruitRepository;

    @Mock
    private FruitMapper fruitMapper;

    @InjectMocks
    private FruitService fruitService;

    private Fruit apple;
    private Fruit banana;
    private FruitResponse appleResponse;
    private FruitResponse bananaResponse;
    private FruitRequest appleRequest;
    private FruitRequest bananaRequest;

    @BeforeEach
    void setUp() {
        apple = new Fruit();
        banana = new Fruit();
        appleResponse = new FruitResponse(1L, "Apple", 23);
        bananaResponse = new FruitResponse(1L, "Banana", 22);
        appleRequest = new FruitRequest("Apple", 23);
        bananaRequest = new FruitRequest("Banana", 22);
    }

    @Test
    void shouldSaveFruit() {
        when(fruitMapper.toEntity(appleRequest)).thenReturn(apple);
        when(fruitRepository.save(apple)).thenReturn(apple);
        when(fruitMapper.toResponse(apple)).thenReturn(appleResponse);

        FruitResponse fruit = fruitService.save(appleRequest);

        assertEquals(appleResponse,fruit);
        verify(fruitRepository).save(apple);
    }

    @Test
    void shouldGetAllTheFruitsInMemory() {
        when(fruitRepository.findAll()).thenReturn(List.of(apple, banana));
        when(fruitMapper.toResponse(apple)).thenReturn(appleResponse);
        when(fruitMapper.toResponse(banana)).thenReturn(bananaResponse);

        List<FruitResponse> fruits = fruitService.getAll();

        assertEquals(2, fruits.size());
        assertEquals("Banana", fruits.get(1).name());
        assertEquals("Apple", fruits.get(0).name());
    }

    @Test
    void shouldGetFruitById() {
        when(fruitRepository.findById(appleResponse.id())).thenReturn(Optional.of(apple));
        when(fruitMapper.toResponse(apple)).thenReturn(appleResponse);

        Optional<FruitResponse> result = fruitService.getFruitById(appleResponse.id());

        assertTrue(result.isPresent());
        assertEquals("Apple", result.get().name());
    }




}
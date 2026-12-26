package cat.itacademy.s04.s02.n01.fruit.controller;

import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n02.provider.model.Provider;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import cat.itacademy.s04.s02.n02.provider.repository.ProviderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

@SpringBootTest
@AutoConfigureMockMvc
class FruitControllerTest {

    private Fruit apple;
    private Fruit orange;
    private Fruit banana;
    private Provider ukfarms;
    private Provider brian;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FruitRepository fruitRepository;

    @Autowired
    private ProviderRepository providerRepository;

    @BeforeEach
    void setUp() {
        fruitRepository.deleteAll();
        providerRepository.deleteAll();

        ukfarms= new Provider("UK Farms", "UK");
        brian= new Provider("Brian", "Germany");
        providerRepository.save(brian);
        providerRepository.save(ukfarms);

        apple = new Fruit("Apple",23, ukfarms);
        orange = new Fruit("Orange",22, ukfarms);
        banana = new Fruit("Banana",23, brian);

    }

    @Test
    void getAllFruits() throws Exception {
        fruitRepository.saveAll(List.of(apple,orange));

        mockMvc.perform(get("/fruit"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[*].name", containsInAnyOrder("Apple","Orange")));
    }

    @Test
    void createFruit() throws Exception {
        String json = """
                {"name": "Apple","weightInKilos": 23, "providerId": %d}
                """.formatted(ukfarms.getId());

        mockMvc.perform(post("/fruit")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Apple"))
                .andExpect(jsonPath("$.weightInKilos").value(23));
    }

    @Test
    void getFruitById() throws Exception {
        fruitRepository.saveAll(List.of(apple,orange));

        mockMvc.perform(get("/fruit/{id}",apple.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Apple"));
    }

    @Test
    void getFruitByName() throws Exception {
        fruitRepository.saveAll(List.of(apple,orange));

        mockMvc.perform(get("/fruit/search").param("name","Apple"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Apple"));
    }

    @Test
    void getFruitByProviderId() throws Exception {
        fruitRepository.saveAll(List.of(apple, orange, banana));

        mockMvc.perform(get("/fruit/filter").param("providerId", String.valueOf(ukfarms.getId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Apple"))
                .andExpect(jsonPath("$[1].name").value("Orange"))
                .andExpect(jsonPath("$[1].weightInKilos").value(22));
    }

    @Test
    void updateFruit() throws Exception {
        fruitRepository.saveAll(List.of(apple,orange));

        String json = """
                {"name": "Apple","weightInKilos": 40,"providerId": %d}
                """.formatted(ukfarms.getId());

        mockMvc.perform(post("/fruit/{id}", apple.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Apple"))
                .andExpect(jsonPath("$.weightInKilos").value(40));
    }

    @Test
    void deleteFruit() throws Exception {
        fruitRepository.saveAll(List.of(apple,orange));

        mockMvc.perform(delete("/fruit/{id}", apple.getId()))
                .andExpect(status().is2xxSuccessful());
    }

    @Test
    void deleteAllFruits() throws Exception {
        fruitRepository.saveAll(List.of(apple,orange));

        mockMvc.perform(delete("/fruit"))
                .andExpect(status().is2xxSuccessful());
    }
}
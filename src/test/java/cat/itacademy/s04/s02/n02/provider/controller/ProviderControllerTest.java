package cat.itacademy.s04.s02.n02.provider.controller;

import cat.itacademy.s04.s02.n01.fruit.model.Fruit;
import cat.itacademy.s04.s02.n01.fruit.repository.FruitRepository;
import cat.itacademy.s04.s02.n02.provider.model.Provider;
import cat.itacademy.s04.s02.n02.provider.repository.ProviderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProviderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProviderRepository providerRepository;

    @Autowired
    private FruitRepository fruitRepository;

    private Fruit manzana;
    private Fruit banana;
    private Provider lagranja;
    private Provider brian;

    @BeforeEach
    public void setup(){

        fruitRepository.deleteAll();
        providerRepository.deleteAll();

        lagranja = new Provider("La Granja", "Spain");
        brian = new Provider("Brian", "UK");
    }

    @Test
    void shouldSaveProvider() throws Exception {
        String json = """
                {"name": "La Granja", "country": "Spain"}
                """;

        mockMvc.perform(post("/provider")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("La Granja"))
                .andExpect(jsonPath("$.country").value("Spain"));
    }

    @Test
    void shouldGetAllProviders() throws Exception {
        providerRepository.saveAll(List.of(lagranja, brian));

        mockMvc.perform(get("/provider"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("La Granja"));
    }

    @Test
    void shouldUpdateProvider() throws Exception {
        Provider saved = providerRepository.save(lagranja);

        String json = """
                {"name": "La Granja New", "country": "Spain"}
                """;

        mockMvc.perform(put("/provider/{id}", saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("La Granja New"));
    }

    @Test
    void shouldDeleteById() throws Exception {
        Provider saved = providerRepository.save(lagranja);

        mockMvc.perform(delete("/provider/{id}", saved.getId()))
                .andExpect(status().isNoContent());

        assertFalse(providerRepository.existsById(saved.getId()));
    }


}
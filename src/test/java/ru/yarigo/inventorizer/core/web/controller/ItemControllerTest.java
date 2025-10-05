package ru.yarigo.inventorizer.core.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.Neo4jContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;
import ru.yarigo.inventorizer.core.persistence.model.item.Category;
import ru.yarigo.inventorizer.core.persistence.model.item.Location;
import ru.yarigo.inventorizer.core.persistence.repository.item.CategoryRepository;
import ru.yarigo.inventorizer.core.persistence.repository.item.ItemRepository;
import ru.yarigo.inventorizer.core.persistence.repository.item.LocationRepository;
import ru.yarigo.inventorizer.core.web.dto.item.ItemCreateRequest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
class ItemControllerTest {
    @Autowired
    ItemRepository itemRepository;
    @Autowired
    LocationRepository locationRepository;
    @Autowired
    CategoryRepository categoryRepository;
    @Autowired
    ObjectMapper objectMapper;
    @Autowired
    MockMvc mockMvc;

    @Container
    static Neo4jContainer<?> neo4jContainer = new Neo4jContainer<>(DockerImageName.parse("neo4j:5.26.12-community"))
            .withoutAuthentication();

    @DynamicPropertySource
    static void neo4jProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.neo4j.uri", () -> neo4jContainer.getBoltUrl());
        registry.add("spring.neo4j.authentication.username", () -> "neo4j");
    }

    @BeforeEach
    void setUp() {
        itemRepository.deleteAll();
        locationRepository.deleteAll();
        categoryRepository.deleteAll();
    }

    @Test
    void post_ShouldSaveItem() throws Exception {
        Location location = new Location();
        locationRepository.save(location);
        Category category = new Category();
        categoryRepository.save(category);

        ItemCreateRequest request = new ItemCreateRequest("name", "description", location.getId(), category.getId());
        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").exists());
    }


}
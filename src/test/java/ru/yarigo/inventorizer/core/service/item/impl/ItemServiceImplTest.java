package ru.yarigo.inventorizer.core.service.item.impl;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import ru.yarigo.inventorizer.core.persistence.model.item.Category;
import ru.yarigo.inventorizer.core.persistence.model.item.Item;
import ru.yarigo.inventorizer.core.persistence.model.item.Location;
import ru.yarigo.inventorizer.core.persistence.repository.item.CategoryRepository;
import ru.yarigo.inventorizer.core.persistence.repository.item.ItemRepository;
import ru.yarigo.inventorizer.core.persistence.repository.item.LocationRepository;
import ru.yarigo.inventorizer.core.service.item.ItemService;
import ru.yarigo.inventorizer.core.web.dto.item.ItemCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.item.ItemResponse;
import ru.yarigo.inventorizer.core.web.dto.item.ItemUpdateRequest;

import java.util.Optional;
import java.util.UUID;

class ItemServiceImplTest {
    private ItemService itemService;
    private ItemRepository itemRepository;
    private LocationRepository locationRepository;
    private CategoryRepository categoryRepository;

    @BeforeEach
    void setUp() {
        itemRepository = Mockito.mock(ItemRepository.class);
        locationRepository = Mockito.mock(LocationRepository.class);
        categoryRepository = Mockito.mock(CategoryRepository.class);
        itemService = new ItemServiceImpl(itemRepository, locationRepository, categoryRepository);
    }


    @Test
    void create_ShouldCreate_IfItemIsUnique() {
        UUID locationId = UUID.randomUUID();
        UUID categoryId = UUID.randomUUID();

        ItemCreateRequest request = new ItemCreateRequest("name", "description", locationId, categoryId);

        Location location = new Location("as", "ds");
        location.setId(locationId);
        Category category = new Category("fd");
        category.setId(categoryId);

        Mockito.when(locationRepository.findById(locationId))
                .thenReturn(Optional.of(location));
        Mockito.when(categoryRepository.findById(categoryId))
                .thenReturn(Optional.of(category));
        Mockito.when(itemRepository.findByNameAndCategoryIdAndLocationId("name", categoryId, locationId))
                .thenReturn(Optional.empty());

        ItemResponse result = itemService.createNode(request);
        Assertions.assertThat(result.name()).isEqualTo("name");

        Mockito.verify(locationRepository, Mockito.times(1))
                .findById(locationId);
        Mockito.verify(categoryRepository, Mockito.times(1))
                .findById(categoryId);
        Mockito.verify(itemRepository, Mockito.times(1))
                .findByNameAndCategoryIdAndLocationId("name", categoryId, locationId);
    }

    @Test
    void findItemsByExample() {
        //TODO: написать этот тест. мне дико лениво. я не хочу это делать
    }

    @Test
    void deleteById_ShouldDelete() {
        UUID id = UUID.randomUUID();
        Item item = new Item("name", "description", null, null);
        item.setId(id);
        itemRepository.save(item);
        Mockito.when(itemRepository.findById(id))
                .thenReturn(Optional.empty());

        itemService.deleteNode(id);
        Mockito.verify(itemRepository, Mockito.times(1))
                .detachDeleteById(id);

        Item result = itemRepository.findById(id).orElse(null);
        Assertions.assertThat(result).isNull();
    }

    @Test
    void update_ShouldUpdate_IfItemExists_AndUnique() {
        UUID categoryId = UUID.randomUUID();
        UUID locationId = UUID.randomUUID();
        UUID itemId = UUID.randomUUID();

        ItemUpdateRequest request = new ItemUpdateRequest("name1", "description1");

        Location location = new Location("as", "ds");
        location.setId(locationId);
        Category category = new Category("fd");
        category.setId(categoryId);
        Item item = new Item("name", "description", location, category);
        item.setId(itemId);

        itemRepository.save(item);
        Mockito.when(itemRepository.findById(itemId))
                .thenReturn(Optional.of(item));
        Mockito.when(itemRepository.findByNameAndCategoryIdAndLocationId("name", categoryId, locationId))
                .thenReturn(Optional.empty());

        ItemResponse result = itemService.updateNode(itemId, request);
        Assertions.assertThat(result.name()).isEqualTo("name1");
    }

    // работает так же как update, но просто обновляет только нужные поля.
    // проверки на уникальность те же
    @Test
    void patch() {
    }
}
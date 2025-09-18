package ru.yarigo.inventorizer.core.service.item.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import ru.yarigo.inventorizer.core.exception.EntityExistsException;
import ru.yarigo.inventorizer.core.mapper.ItemMapper;
import ru.yarigo.inventorizer.core.persistence.model.item.Category;
import ru.yarigo.inventorizer.core.persistence.model.item.Item;
import ru.yarigo.inventorizer.core.persistence.model.item.Location;
import ru.yarigo.inventorizer.core.persistence.repository.item.CategoryRepository;
import ru.yarigo.inventorizer.core.persistence.repository.item.ItemRepository;
import ru.yarigo.inventorizer.core.persistence.repository.item.LocationRepository;
import ru.yarigo.inventorizer.core.service.item.ItemService;
import ru.yarigo.inventorizer.core.web.dto.item.ItemCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.item.ItemPatchRequest;
import ru.yarigo.inventorizer.core.web.dto.item.ItemResponse;
import ru.yarigo.inventorizer.core.web.dto.item.ItemUpdateRequest;
import ru.yarigo.inventorizer.core.exception.EntityNotFoundException;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;
    private final LocationRepository locationRepository;
    private final CategoryRepository categoryRepository;

    private Location findLocationById(Long id) {
        return locationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Location with id " + id + " not found"));
    }

    private Category findCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category with id " + id + " not found"));
    }

    @Transactional
    @Override
    public ItemResponse create(ItemCreateRequest item) {
        Category cat = findCategoryById(item.categoryId());
        Location loc = findLocationById(item.locationId());

        if (itemRepository.findByNameAndCategoryIdAndLocationId(item.name(), item.categoryId(), item.locationId()).isPresent()) {
            throw new EntityExistsException(item.name() + " already exists in location " + item.locationId() + " and category " + item.categoryId());
        }

        Item itm = new Item(item.name(), item.description(), loc, cat);

        itemRepository.save(itm);

        return itemMapper.toItemResponse(itm);
    }

    @Override
    public ItemResponse findById(Long id) {
        return itemRepository.findById(id)
                .map(itemMapper::toItemResponse)
                .orElseThrow(() -> new EntityNotFoundException("Item not found with id: " + id));
    }

    @Override
    public List<ItemResponse> findItemsByExample(String name, String description, Long categoryId, Long locationId) {
        Item probe = new Item();

        if (StringUtils.isNotBlank(name)) probe.setName(name);
        if (StringUtils.isNotBlank(description)) probe.setDescription(description);
        if (categoryId != null) probe.setCategory(findCategoryById(categoryId));
        if (locationId != null) probe.setLocation(findLocationById(locationId));

        Example<Item> example = Example.of(probe);

        return itemRepository.findAll(example).stream()
                .map(itemMapper::toItemResponse)
                .toList();
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        itemRepository.detachDeleteById(id);
    }

    @Transactional
    @Override
    public ItemResponse update(ItemUpdateRequest item, Long id) {
        Item itm = itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Item not found with id: " + id));

        Long locationId = itm.getLocation().getId();
        Long categoryId = itm.getCategory().getId();

        Optional<Item> duplicate = itemRepository.findByNameAndCategoryIdAndLocationId(item.name(), categoryId, locationId);
        if (duplicate.isPresent() && !duplicate.get().getId().equals(itm.getId())) {
            throw new EntityExistsException("Item with name " +  item.name() + " already exists in location " + locationId + " and category " + categoryId);
        }

        itm.setName(item.name());
        itm.setDescription(item.description());

        itemRepository.save(itm);

        return itemMapper.toItemResponse(itm);
    }

    @Transactional
    @Override
    public ItemResponse patch(ItemPatchRequest item, Long id) {
        Item itm = itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Item not found with id: " + id));

        Long locationId = itm.getLocation().getId();
        Long categoryId = itm.getCategory().getId();

        if (StringUtils.isNotBlank(item.name())) {
            Optional<Item> duplicate = itemRepository.findByNameAndCategoryIdAndLocationId(item.name(), categoryId, locationId);
            if (duplicate.isPresent() && !duplicate.get().getId().equals(itm.getId())) {
                throw new EntityExistsException("Item with name " + item.name() + " already exists in location " + locationId);
            }
        }

        if (StringUtils.isNotBlank(item.name())) itm.setName(item.name());
        if (StringUtils.isNotBlank(item.description())) itm.setDescription(item.description());

        itemRepository.save(itm);

        return itemMapper.toItemResponse(itm);
    }
}

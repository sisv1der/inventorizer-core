package ru.yarigo.inventorizer.core.service.item;

import ru.yarigo.inventorizer.core.web.dto.item.ItemCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.item.ItemPatchRequest;
import ru.yarigo.inventorizer.core.web.dto.item.ItemResponse;
import ru.yarigo.inventorizer.core.web.dto.item.ItemUpdateRequest;

import java.util.List;

public interface ItemService {
    ItemResponse create(ItemCreateRequest item);

    ItemResponse findById(Long id);
    List<ItemResponse> findItemsByExample(String name, String description, Long categoryId, Long locationId);

    void deleteById(Long id);

    ItemResponse update(ItemUpdateRequest item, Long id);
    ItemResponse patch(ItemPatchRequest item, Long id);
}

package ru.yarigo.inventorizer.core.service.item;

import ru.yarigo.inventorizer.core.web.dto.item.ItemCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.item.ItemPatchRequest;
import ru.yarigo.inventorizer.core.web.dto.item.ItemResponse;
import ru.yarigo.inventorizer.core.web.dto.item.ItemUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface ItemService {
    ItemResponse create(ItemCreateRequest item);

    ItemResponse findById(UUID id);
    List<ItemResponse> findItemsByExample(String name, String description, UUID categoryId, UUID locationId);

    void deleteById(UUID id);

    ItemResponse update(ItemUpdateRequest item, UUID id);
    ItemResponse patch(ItemPatchRequest item, UUID id);
}

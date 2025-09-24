package ru.yarigo.inventorizer.core.service.item;

import ru.yarigo.inventorizer.core.web.dto.category.CategoryCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryNodeResponse;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    CategoryNodeResponse createNode(CategoryCreateRequest category);
    void deleteNode(UUID id);
    CategoryNodeResponse getNode(UUID id);
    List<CategoryNodeResponse> getAllNodes();
    CategoryNodeResponse updateNode(UUID id, CategoryUpdateRequest category);
}

package ru.yarigo.inventorizer.core.service.item;

import ru.yarigo.inventorizer.core.web.dto.category.CategoryCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryNodeResponse;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryUpdateRequest;

import java.util.List;

public interface CategoryService {
    CategoryNodeResponse createNode(CategoryCreateRequest category);
    void deleteNode(Long id);
    CategoryNodeResponse getNode(Long id);
    List<CategoryNodeResponse> getAllNodes();
    CategoryNodeResponse updateNode(Long id, CategoryUpdateRequest category);
}

package ru.yarigo.inventorizer.core.service.item;

import ru.yarigo.inventorizer.core.web.dto.category.CategoryCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryNodeResponse;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryUpdateRequest;

import java.util.UUID;

public interface CategoryService
        extends NodeService<CategoryCreateRequest, CategoryNodeResponse, CategoryUpdateRequest, UUID> {
}

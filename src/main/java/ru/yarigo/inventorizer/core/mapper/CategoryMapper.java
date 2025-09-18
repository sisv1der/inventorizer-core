package ru.yarigo.inventorizer.core.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.yarigo.inventorizer.core.persistence.model.item.Category;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryNodeResponse;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoryMapper {
    @Mapping(target = "parentId", expression = "java(category.getParent().map(Category::getId).orElse(null))")
    CategoryNodeResponse toCategoryNodeResponse(Category category);
}

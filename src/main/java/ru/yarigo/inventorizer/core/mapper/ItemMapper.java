package ru.yarigo.inventorizer.core.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.yarigo.inventorizer.core.persistence.model.item.Item;
import ru.yarigo.inventorizer.core.web.dto.item.ItemResponse;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        imports = {
                ru.yarigo.inventorizer.core.persistence.model.item.Location.class,
                ru.yarigo.inventorizer.core.persistence.model.item.Category.class
        }
)
public interface ItemMapper {
    @Mapping(source = "location.id", target = "locationId")
    @Mapping(source = "category.id", target = "categoryId")
    ItemResponse toItemResponse(Item item);
}

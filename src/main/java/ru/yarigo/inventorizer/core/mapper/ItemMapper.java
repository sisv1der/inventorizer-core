package ru.yarigo.inventorizer.core.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import ru.yarigo.inventorizer.core.persistence.model.item.Item;
import ru.yarigo.inventorizer.core.web.dto.item.ItemResponse;

import java.util.UUID;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ItemMapper {
    static ItemResponse toItemResponse(Item item) {
        if ( item == null ) return null;

        UUID id = item.getId();
        String name = item.getName();
        String description = item.getDescription();

        UUID locationId = item.getLocation().getId();
        UUID categoryId = item.getCategory().getId();

        return new ItemResponse( id, name, description, locationId, categoryId );
    }
}

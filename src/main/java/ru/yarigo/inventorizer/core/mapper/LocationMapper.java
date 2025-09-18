package ru.yarigo.inventorizer.core.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.yarigo.inventorizer.core.persistence.model.item.Location;
import ru.yarigo.inventorizer.core.web.dto.location.LocationNodeResponse;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface LocationMapper {
    @Mapping(target = "parentId", expression = "java(location.getParent().map(Location::getId).orElse(null))")
    LocationNodeResponse toLocationNodeResponse(Location location);
}

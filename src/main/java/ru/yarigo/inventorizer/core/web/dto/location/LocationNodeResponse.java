package ru.yarigo.inventorizer.core.web.dto.location;

public record LocationNodeResponse(Long id,
                                   String name,
                                   String description,
                                   Long parentId) {
}

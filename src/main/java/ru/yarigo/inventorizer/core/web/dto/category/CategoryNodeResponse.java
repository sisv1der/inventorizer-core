package ru.yarigo.inventorizer.core.web.dto.category;

public record CategoryNodeResponse(Long id,
                                   String name,
                                   Long parentId) {
}

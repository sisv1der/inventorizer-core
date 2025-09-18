package ru.yarigo.inventorizer.core.web.dto.item;

public record ItemResponse(Long id,
                           String name,
                           String description,
                           Long locationId,
                           Long categoryId) {
}

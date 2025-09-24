package ru.yarigo.inventorizer.core.web.dto.item;

import java.util.UUID;

public record ItemResponse(UUID id,
                           String name,
                           String description,
                           UUID locationId,
                           UUID categoryId) {
}

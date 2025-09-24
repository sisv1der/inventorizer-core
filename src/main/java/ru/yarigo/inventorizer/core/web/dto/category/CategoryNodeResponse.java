package ru.yarigo.inventorizer.core.web.dto.category;

import java.util.UUID;

public record CategoryNodeResponse(UUID id,
                                   String name,
                                   UUID parentId) {
}

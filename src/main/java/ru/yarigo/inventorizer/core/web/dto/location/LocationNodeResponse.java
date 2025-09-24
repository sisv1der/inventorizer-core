package ru.yarigo.inventorizer.core.web.dto.location;

import java.util.UUID;

public record LocationNodeResponse(UUID id,
                                   String name,
                                   String description,
                                   UUID parentId) {
}

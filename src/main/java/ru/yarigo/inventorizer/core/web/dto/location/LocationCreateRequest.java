package ru.yarigo.inventorizer.core.web.dto.location;

import jakarta.validation.constraints.NotNull;

public record LocationCreateRequest(@NotNull String name,
                                    String description,
                                    Long parentId) {
}

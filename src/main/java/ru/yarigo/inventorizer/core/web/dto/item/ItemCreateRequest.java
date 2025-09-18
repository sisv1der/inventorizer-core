package ru.yarigo.inventorizer.core.web.dto.item;

import jakarta.validation.constraints.NotNull;

public record ItemCreateRequest(@NotNull String name,
                                String description,
                                @NotNull Long locationId,
                                @NotNull Long categoryId) {
}

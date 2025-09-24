package ru.yarigo.inventorizer.core.web.dto.item;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ItemCreateRequest(@NotNull String name,
                                String description,
                                @NotNull UUID locationId,
                                @NotNull UUID categoryId) {
}

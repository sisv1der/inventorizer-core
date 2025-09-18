package ru.yarigo.inventorizer.core.web.dto.item;

import jakarta.validation.constraints.NotNull;

public record ItemUpdateRequest(@NotNull String name,
                                @NotNull String description) {
}

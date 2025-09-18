package ru.yarigo.inventorizer.core.web.dto.category;

import jakarta.validation.constraints.NotNull;

public record CategoryUpdateRequest(@NotNull String name) {
}

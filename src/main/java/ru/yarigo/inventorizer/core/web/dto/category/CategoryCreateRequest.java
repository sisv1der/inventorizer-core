package ru.yarigo.inventorizer.core.web.dto.category;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CategoryCreateRequest(@NotNull String name,
                                    UUID parentId) {
}

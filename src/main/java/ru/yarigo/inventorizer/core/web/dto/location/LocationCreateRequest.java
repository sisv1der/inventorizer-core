package ru.yarigo.inventorizer.core.web.dto.location;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record LocationCreateRequest(@NotNull String name,
                                    String description,
                                    UUID parentId) {
}

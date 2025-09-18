package ru.yarigo.inventorizer.core.web.dto.location;

import jakarta.validation.constraints.NotNull;

public record LocationUpdateRequest(@NotNull String name,
                                    String description) {
}

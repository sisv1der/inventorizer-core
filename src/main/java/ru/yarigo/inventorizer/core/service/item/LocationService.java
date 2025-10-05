package ru.yarigo.inventorizer.core.service.item;

import ru.yarigo.inventorizer.core.web.dto.location.*;

import java.util.UUID;

public interface LocationService
        extends NodeServicePatchable<LocationCreateRequest, LocationNodeResponse, LocationUpdateRequest, LocationPatchRequest, UUID> {

}
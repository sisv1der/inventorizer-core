package ru.yarigo.inventorizer.core.service.item;

import ru.yarigo.inventorizer.core.web.dto.location.*;

import java.util.List;
import java.util.UUID;

public interface LocationService {
    LocationNodeResponse createNode(LocationCreateRequest location);
    void deleteNode(UUID id);
    LocationNodeResponse patchNode(UUID id, LocationPatchRequest location);
    LocationNodeResponse getNode(UUID id);
    List<LocationNodeResponse> getAllNodes();
    LocationNodeResponse updateNode(UUID id, LocationUpdateRequest location);
}

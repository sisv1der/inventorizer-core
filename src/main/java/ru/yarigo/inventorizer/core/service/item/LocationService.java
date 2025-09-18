package ru.yarigo.inventorizer.core.service.item;

import ru.yarigo.inventorizer.core.web.dto.location.*;

import java.util.List;

public interface LocationService {
    LocationNodeResponse createNode(LocationCreateRequest location);
    void deleteNode(Long id);
    LocationNodeResponse patchNode(Long id, LocationPatchRequest location);
    LocationNodeResponse getNode(Long id);
    List<LocationNodeResponse> getAllNodes();
    LocationNodeResponse updateNode(Long id, LocationUpdateRequest location);
}

package ru.yarigo.inventorizer.core.service.item.impl;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.mockito.Mockito;
import ru.yarigo.inventorizer.core.exception.EntityNotFoundException;
import ru.yarigo.inventorizer.core.mapper.LocationMapper;
import ru.yarigo.inventorizer.core.persistence.model.item.Location;
import ru.yarigo.inventorizer.core.persistence.repository.item.LocationRepository;
import ru.yarigo.inventorizer.core.service.item.LocationService;
import ru.yarigo.inventorizer.core.web.dto.location.LocationCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.location.LocationNodeResponse;
import ru.yarigo.inventorizer.core.web.dto.location.LocationPatchRequest;

import java.util.Optional;
import java.util.UUID;

class LocationServiceImplTest {
    private LocationRepository locationRepository;
    private LocationService locationService;
    @BeforeEach
    void setUp() {
        locationRepository = Mockito.mock(LocationRepository.class);
        locationService = new LocationServiceImpl(locationRepository, Mappers.getMapper(LocationMapper.class));
    }

    @Test
    void createNode_ShouldCreateLocation_IfParentIdIsNull() {
        LocationCreateRequest request = new LocationCreateRequest("Name", "Description", null);

        LocationNodeResponse result = locationService.createNode(request);
        Assertions.assertThat(result.name()).isEqualTo("Name");

        Mockito.verify(locationRepository, Mockito.times(1)).save(Mockito.any());
    }

    @Test
    void createNode_ShouldCreateLocation_IfParentIdIsNotNullAndLocationIsUniqueAtThatLevel() {
        UUID parentId = UUID.randomUUID();
        LocationCreateRequest request = new LocationCreateRequest("Name", "Description", parentId);
        Location parent = new Location("parent", null);
        parent.setId(parentId);

        Mockito.when(locationRepository.findById(Mockito.any()))
                .thenReturn(Optional.of(parent));

        LocationNodeResponse result = locationService.createNode(request);
        Assertions.assertThat(result.name()).isEqualTo("Name");

        Mockito.verify(locationRepository, Mockito.times(1)).findById(Mockito.any());
        Mockito.verify(locationRepository, Mockito.times(1)).findByNameAndParentId(Mockito.any(), Mockito.any());
        Mockito.verify(locationRepository, Mockito.times(1)).save(Mockito.any());
    }

    @Test
    void createNode_ShouldReturn404_IfParentNotFound() {
        UUID parentId = UUID.randomUUID();
        LocationCreateRequest request = new LocationCreateRequest("Name", "Description", parentId);
        Mockito.when(locationRepository.findById(parentId))
                .thenReturn(Optional.empty());

        Assertions.assertThatThrownBy(() -> locationService.createNode(request))
                .isInstanceOf(EntityNotFoundException.class);

        Mockito.verify(locationRepository, Mockito.times(1)).findById(Mockito.any());
        Mockito.verify(locationRepository, Mockito.times(0)).findByNameAndParentId(Mockito.any(), Mockito.any());
        Mockito.verify(locationRepository, Mockito.times(0)).save(Mockito.any());
    } // Остальное должно работать раз это работает, я не буду писать такие тупые тесты на каждый очевидный исход

    @Test
    void patchNode_ShouldPatchLocation_IfParentIdIsNullAndLocationIsUniqueAtThatLevel() {
        Location node = new Location();
        UUID id = UUID.randomUUID();
        node.setId(id);
        node.setName("Name");
        node.setDescription("Description");

        LocationPatchRequest loc = new LocationPatchRequest("newName", null);

        Mockito.when(locationRepository.findById(id))
                .thenReturn(Optional.of(node));
        Mockito.when(locationRepository.findByNameAndParentIsNull(loc.name()))
                .thenReturn(Optional.empty());

        LocationNodeResponse result = locationService.patchNode(id, loc);
        Assertions.assertThat(result.name()).isEqualTo("newName");
        Assertions.assertThat(result.description()).isEqualTo("Description");
    }

    @Test
    void patchNode_ShouldPatchLocation_IfParentIdIsNotNullAndLocationIsUniqueAtThatLevel() {
        Location node = new Location();
        UUID nodeId = UUID.randomUUID();
        node.setId(nodeId);
        node.setName("Name");
        node.setDescription("Description");

        Location patched =  new Location();
        UUID patchedId = UUID.randomUUID();
        patched.setId(patchedId);
        patched.setName("patchedName");
        patched.setDescription("patchedDescription");
        patched.setParent(node);

        LocationPatchRequest loc = new LocationPatchRequest(null, "newDescription");

        Mockito.when(locationRepository.findById(patchedId))
                .thenReturn(Optional.of(patched));

        LocationNodeResponse result = locationService.patchNode(patchedId, loc);

        Assertions.assertThat(result.name()).isEqualTo("patchedName");
        Assertions.assertThat(result.description()).isEqualTo("newDescription");
        Assertions.assertThat(result.parentId()).isEqualTo(nodeId);
    }

    @Test
    void deleteNode_ShouldDeleteLocation_IfNodeHasNoIncomingRelations() {
        Location node = new Location();
        UUID nodeId = UUID.randomUUID();
        node.setId(nodeId);
        Mockito.when(locationRepository.hasIncomingRelations(nodeId))
                .thenReturn(Optional.empty());

        locationService.deleteNode(nodeId);
        Mockito.verify(locationRepository, Mockito.times(1))
                .detachDeleteById(nodeId);
        Mockito.verify(locationRepository, Mockito.times(1))
                .hasIncomingRelations(nodeId);

    }

    @Test
    void deleteNode_ShouldNotDeleteLocation_IfNodeHasIncomingRelations() {
        Location node = new Location();
        UUID nodeId = UUID.randomUUID();
        node.setId(nodeId);
        Mockito.when(locationRepository.hasIncomingRelations(nodeId))
                .thenReturn(Optional.of(node));
        Assertions.assertThatThrownBy(() -> locationService.deleteNode(nodeId))
                .isInstanceOf(IllegalStateException.class);


        Mockito.verify(locationRepository, Mockito.times(1))
                .hasIncomingRelations(nodeId);
        Mockito.verify(locationRepository, Mockito.times(0))
                .detachDeleteById(nodeId);

    }
}
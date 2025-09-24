package ru.yarigo.inventorizer.core.service.item.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.yarigo.inventorizer.core.exception.EntityExistsException;
import ru.yarigo.inventorizer.core.exception.EntityNotFoundException;
import ru.yarigo.inventorizer.core.mapper.LocationMapper;
import ru.yarigo.inventorizer.core.persistence.model.item.Location;
import ru.yarigo.inventorizer.core.persistence.repository.item.LocationRepository;
import ru.yarigo.inventorizer.core.service.item.LocationService;
import ru.yarigo.inventorizer.core.web.dto.location.LocationCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.location.LocationNodeResponse;
import ru.yarigo.inventorizer.core.web.dto.location.LocationPatchRequest;
import ru.yarigo.inventorizer.core.web.dto.location.LocationUpdateRequest;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class LocationServiceImpl implements LocationService {
    private final LocationRepository locationRepository;
    private final LocationMapper locationMapper;

    @Override
    @Transactional
    public LocationNodeResponse createNode(LocationCreateRequest location) {
        Location loc = new Location(location.name(), location.description());

        if (location.parentId() != null) {
            Location parent = locationRepository.findById(location.parentId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Entity with id " + location.parentId() + " not found"
                    ));
            if (locationRepository.findByNameAndParentId(loc.getName(), parent.getId()).isPresent()) {
                throw new EntityExistsException("Location with name " + loc.getName() + " already exists");
            }
            loc.setParent(parent);
        } else {
            if (locationRepository.findByNameAndParentIsNull(loc.getName()).isPresent()) {
                throw new EntityExistsException("Location with name " + loc.getName() + " already exists");
            }
        }

        locationRepository.save(loc);
        return locationMapper.toLocationNodeResponse(loc);
    }

    @Override
    @Transactional
    public void deleteNode(UUID id) {
        if (locationRepository.hasIncomingRelations(id).isPresent()) {
            throw new IllegalStateException("Cannot delete node with incoming relation with id " + id);
        }
        locationRepository.detachDeleteById(id);
    }

    @Override
    @Transactional
    public LocationNodeResponse patchNode(UUID id, LocationPatchRequest location) {
        Location loc = locationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entity with id " + id + " not found"));

        UUID parentId = loc.getParent().map(Location::getId).orElse(null);
        boolean exists = location.name() != null && (
                parentId != null
                        ? locationRepository.findByNameAndParentId(location.name(), parentId).isPresent()
                        : locationRepository.findByNameAndParentIsNull(location.name()).isPresent()
        );
        if (exists) {
            throw new EntityExistsException("Location with name " + location.name() + " already exists");
        }

        if (location.name() != null) loc.setName(location.name());
        if (location.description() != null) loc.setDescription(location.description());
        return locationMapper.toLocationNodeResponse(loc);
    }

    @Override
    public LocationNodeResponse getNode(UUID id) {
        return locationRepository.findById(id)
                .map(locationMapper::toLocationNodeResponse)
                .orElseThrow(() -> new EntityNotFoundException("Entity with id " + id + " not found")
                );
    }

    @Override
    public List<LocationNodeResponse> getAllNodes() {
        return locationRepository.findAll().stream()
                .map(locationMapper::toLocationNodeResponse)
                .collect(Collectors.toList()
                );
    }

    @Override
    @Transactional
    public LocationNodeResponse updateNode(UUID id, LocationUpdateRequest location) {
        Location loc = locationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entity with id " + id + " not found"));

        UUID parentId = loc.getParent().map(Location::getId).orElse(null);
        boolean exists = parentId != null
                ? locationRepository.findByNameAndParentId(location.name(), parentId).isPresent()
                : locationRepository.findByNameAndParentIsNull(location.name()).isPresent();
        if (exists) {
            throw new EntityExistsException("Location with name " + location.name() + " already exists");
        }

        loc.setName(location.name());
        loc.setDescription(location.description());

        locationRepository.save(loc);

        return locationMapper.toLocationNodeResponse(loc);
    }
}

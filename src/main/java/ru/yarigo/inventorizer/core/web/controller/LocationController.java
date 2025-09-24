package ru.yarigo.inventorizer.core.web.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ru.yarigo.inventorizer.core.service.item.LocationService;
import ru.yarigo.inventorizer.core.web.dto.location.LocationCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.location.LocationNodeResponse;
import ru.yarigo.inventorizer.core.web.dto.location.LocationPatchRequest;
import ru.yarigo.inventorizer.core.web.dto.location.LocationUpdateRequest;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/locations")
public class LocationController {
    private final LocationService locationService;

    @GetMapping
    public ResponseEntity<List<LocationNodeResponse>> getAll() {
        return ResponseEntity.ok().body(locationService.getAllNodes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocationNodeResponse> getById(@PathVariable @NotNull UUID id) {
        return ResponseEntity.ok().body(locationService.getNode(id));
    }

    @PostMapping
    public ResponseEntity<LocationNodeResponse> create(@RequestBody @Valid LocationCreateRequest request) {
        LocationNodeResponse loc = locationService.createNode(request);

        URI responseUri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(loc.id())
                .toUri();

        return ResponseEntity.created(responseUri).body(loc);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LocationNodeResponse> update(@PathVariable @NotNull UUID id,
                                                       @RequestBody @Valid LocationUpdateRequest request) {
        LocationNodeResponse loc = locationService.updateNode(id, request);
        return ResponseEntity.ok().body(loc);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<LocationNodeResponse> patch(@PathVariable @NotNull UUID id,
                                                      @RequestBody @Valid LocationPatchRequest request) {
        LocationNodeResponse loc = locationService.patchNode(id, request);
        return ResponseEntity.ok().body(loc);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NotNull UUID id) {
        locationService.deleteNode(id);
        return ResponseEntity.noContent().build();
    }
}

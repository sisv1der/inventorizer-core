package ru.yarigo.inventorizer.core.web.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ru.yarigo.inventorizer.core.service.item.ItemService;
import ru.yarigo.inventorizer.core.web.dto.item.ItemCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.item.ItemPatchRequest;
import ru.yarigo.inventorizer.core.web.dto.item.ItemResponse;
import ru.yarigo.inventorizer.core.web.dto.item.ItemUpdateRequest;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@Validated
@RequiredArgsConstructor
@RequestMapping("api/items")
public class ItemController {
    private final ItemService itemService;

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponse> findById(@PathVariable @NotNull UUID id) {
        return ResponseEntity.ok().body(itemService.findNodeById(id));
    }

    @GetMapping
    public ResponseEntity<List<ItemResponse>> findItems(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) UUID categoryId,
            @RequestParam(required = false) UUID locationId) {
        List<ItemResponse> items = itemService.findItemsByExample(name, description, categoryId, locationId);
        return ResponseEntity.ok().body(items);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NotNull UUID id) {
        itemService.deleteNode(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<ItemResponse> post(@RequestBody @Valid ItemCreateRequest itemCreateRequest) {
        ItemResponse item = itemService.createNode(itemCreateRequest);

        URI itemUri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(item.id())
                .toUri();

        return ResponseEntity.created(itemUri).body(item);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemResponse> put(
            @RequestBody @Valid ItemUpdateRequest itemUpdateRequest,
            @PathVariable @NotNull UUID id) {
        ItemResponse item = itemService.updateNode(id, itemUpdateRequest);
        return ResponseEntity.ok().body(item);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ItemResponse> patch(
            @RequestBody @Valid ItemPatchRequest itemPatchRequest,
            @PathVariable @NotNull UUID id) {
        ItemResponse item = itemService.patchNode(id, itemPatchRequest);
        return ResponseEntity.ok().body(item);
    }
}

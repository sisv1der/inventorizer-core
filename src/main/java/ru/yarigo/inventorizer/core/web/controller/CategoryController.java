package ru.yarigo.inventorizer.core.web.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ru.yarigo.inventorizer.core.service.item.CategoryService;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryNodeResponse;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryUpdateRequest;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<CategoryNodeResponse>> getAll() {
        return ResponseEntity.ok().body(categoryService.getAllNodes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryNodeResponse> getById(@PathVariable @NotNull UUID id) {
        return ResponseEntity.ok().body(categoryService.getNode(id));
    }

    @PostMapping
    public ResponseEntity<CategoryNodeResponse> create(@RequestBody @Valid CategoryCreateRequest request) {
        CategoryNodeResponse cat = categoryService.createNode(request);

        URI categoryUri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(cat.id())
                .toUri();

        return ResponseEntity.created(categoryUri).body(cat);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryNodeResponse> update(@PathVariable @NotNull UUID id,
                                                       @RequestBody @Valid CategoryUpdateRequest request) {
        CategoryNodeResponse cat = categoryService.updateNode(id, request);
        return ResponseEntity.ok().body(cat);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NotNull UUID id) {
        categoryService.deleteNode(id);
        return ResponseEntity.noContent().build();
    }
}

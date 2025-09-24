package ru.yarigo.inventorizer.core.service.item.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.yarigo.inventorizer.core.exception.EntityExistsException;
import ru.yarigo.inventorizer.core.exception.EntityNotFoundException;
import ru.yarigo.inventorizer.core.mapper.CategoryMapper;
import ru.yarigo.inventorizer.core.persistence.model.item.Category;
import ru.yarigo.inventorizer.core.persistence.repository.item.CategoryRepository;
import ru.yarigo.inventorizer.core.service.item.CategoryService;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryCreateRequest;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryNodeResponse;
import ru.yarigo.inventorizer.core.web.dto.category.CategoryUpdateRequest;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional
    public CategoryNodeResponse createNode(CategoryCreateRequest category) {
        Category cat = new Category(category.name());

        if (category.parentId() != null) {
            Category parent = categoryRepository.findById(category.parentId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Entity with id " + category.parentId() + " not found"
                    ));
            if (categoryRepository.findByNameAndParentId(category.name(), category.parentId()).isPresent()) {
                throw new EntityExistsException("Category with name " + category.name() + " already exists");
            }
            cat.setParent(parent);
        } else {
            if (categoryRepository.findByNameAndParentIsNull(category.name()).isPresent()) {
                throw new EntityExistsException("Category with name " + category.name() + " already exists");
            }
        }

        categoryRepository.save(cat);
        return categoryMapper.toCategoryNodeResponse(cat);
    }

    @Transactional
    @Override
    public void deleteNode(UUID id) {
        if (categoryRepository.hasIncomingRelations(id).isPresent()) {
            throw new EntityExistsException("Cannot delete node with incoming relation with id " + id);
        }
        categoryRepository.detachDeleteById(id);
    }

    @Override
    public CategoryNodeResponse getNode(UUID id) {
        return categoryRepository.findById(id)
                .map(categoryMapper::toCategoryNodeResponse)
                .orElseThrow(() -> new EntityNotFoundException("Category with id " + id + " not found")
                );
    }

    @Override
    public List<CategoryNodeResponse> getAllNodes() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toCategoryNodeResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public CategoryNodeResponse updateNode(UUID id, CategoryUpdateRequest category) {
        Category cat = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category with id " + id + " not found"));

        UUID parentId = cat.getParent().map(Category::getId).orElse(null);
        boolean exists = parentId != null
                ? categoryRepository.findByNameAndParentId(category.name(), parentId).isPresent()
                : categoryRepository.findByNameAndParentIsNull(category.name()).isPresent();
        if (exists) {
            throw new EntityExistsException("Category with name " + category.name() + " already exists");
        }

        cat.setName(category.name());

        categoryRepository.save(cat);
        return categoryMapper.toCategoryNodeResponse(categoryRepository.save(cat));
    }
}

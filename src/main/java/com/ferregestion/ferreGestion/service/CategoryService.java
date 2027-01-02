package com.ferregestion.ferreGestion.service;

import com.ferregestion.ferreGestion.dto.CategoryRequest;
import com.ferregestion.ferreGestion.model.Category;
import com.ferregestion.ferreGestion.repository.CategoryRepository;
import com.ferregestion.ferreGestion.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Optional<Category> findById(UUID id) {
        return categoryRepository.findById(id);
    }

    public Optional<Category> update(UUID id, CategoryRequest categoryRequest) {
        Optional<Category> found = categoryRepository.findById(id);
        if (found.isEmpty()) {
            return found;
        }
        Category category = found.get();
        category.setCategoryName(categoryRequest.categoryName());
        return Optional.of(categoryRepository.save(category));
    }

    // Devuelve false si el id no existe. Una categoría en uso no se borra.
    public boolean delete(UUID id) {
        Optional<Category> found = categoryRepository.findById(id);
        if (found.isEmpty()) {
            return false;
        }
        if (productRepository.existsByCategorySet_Id(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La categoría tiene productos");
        }
        categoryRepository.delete(found.get());
        return true;
    }

    public Category create(CategoryRequest categoryRequest) {
        Category category = new Category();
        category.setCategoryName(categoryRequest.categoryName());
        return categoryRepository.save(category);
    }
}

package com.ferregestion.ferreGestion.service;

import com.ferregestion.ferreGestion.dto.CategoryRequest;
import com.ferregestion.ferreGestion.model.Category;
import com.ferregestion.ferreGestion.repository.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category create(CategoryRequest categoryRequest) {
        Category category = new Category();
        category.setCategoryName(categoryRequest.categoryName());
        return categoryRepository.save(category);
    }
}

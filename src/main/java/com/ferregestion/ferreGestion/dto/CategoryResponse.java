package com.ferregestion.ferreGestion.dto;

import com.ferregestion.ferreGestion.model.Category;

import java.util.UUID;

public record CategoryResponse(UUID id, String categoryName) {

    public static CategoryResponse from(Category category) {
        return new CategoryResponse(category.getId(), category.getCategoryName());
    }
}

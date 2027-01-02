package com.ferregestion.ferreGestion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(
        @Size(min = 3, max = 50)
        @NotBlank String categoryName
) {
}

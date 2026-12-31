package com.ferregestion.ferreGestion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CustomerRequest(
        @NotBlank @Size(min = 2, max = 255)
        String customerName,
        @NotBlank @Pattern(regexp = "^\\d{10,15}$")
        String customerPhone
) {
}

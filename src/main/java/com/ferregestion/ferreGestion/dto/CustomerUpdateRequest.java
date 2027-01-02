package com.ferregestion.ferreGestion.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// PATCH: un dato en null significa "no cambiar".
public record CustomerUpdateRequest(
        @Pattern(regexp = "^.*\\S.*$") @Size(min = 2, max = 255)
        String customerName,
        @Pattern(regexp = "^\\d{10,15}$")
        String customerPhone
) {
}

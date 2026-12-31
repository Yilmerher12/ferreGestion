package com.ferregestion.ferreGestion.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// PATCH: un dato en null significa "no cambiar".
public record SupplierUpdateRequest(
        @Pattern(regexp = "^.*\\S.*$") @Size(min = 2, max = 255)
        String supplierName,
        @Pattern(regexp = "^\\d{10,15}$")
        String supplierPhoneNumber
) {
}

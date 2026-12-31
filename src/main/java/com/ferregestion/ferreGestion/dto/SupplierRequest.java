package com.ferregestion.ferreGestion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SupplierRequest(
        @NotBlank @Size(min =2,max = 255)
        String supplierName,
        @NotBlank @Pattern(regexp = "^\\d{10,15}$")
        String supplierPhoneNumber
    ) {
}

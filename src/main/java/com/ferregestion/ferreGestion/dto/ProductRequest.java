package com.ferregestion.ferreGestion.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

public record ProductRequest(
        @NotBlank @Pattern(regexp= "^[A-Z]{4}-\\d{3}$") String productCode,
        @NotBlank @Size(min = 3, max = 100) String productName,
        @Positive @NotNull @Digits(integer = 10, fraction = 2) BigDecimal productPrice,
        @NotNull @PositiveOrZero Integer productStock,
        @NotNull UUID supplierId,
        @NotEmpty Set<@NotNull UUID> categoryIds ) {
}

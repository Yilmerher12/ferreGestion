package com.ferregestion.ferreGestion.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductUpdateRequest(
        @Pattern(regexp = "^.*\\S.*$") @Size(min = 3, max = 100) String productName,
        @Positive @Digits(integer = 10, fraction = 2) BigDecimal productPrice) {
}

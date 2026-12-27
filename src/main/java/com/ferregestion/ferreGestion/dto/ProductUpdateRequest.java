package com.ferregestion.ferreGestion.dto;

import java.math.BigDecimal;

public record ProductUpdateRequest(String productName, BigDecimal productPrice) {
}

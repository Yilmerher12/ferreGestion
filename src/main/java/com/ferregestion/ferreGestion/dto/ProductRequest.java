package com.ferregestion.ferreGestion.dto;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

public record ProductRequest(String productCode, String productName, BigDecimal productPrice, int productStock, UUID supplierId, Set<UUID> categoryIds ) {
}

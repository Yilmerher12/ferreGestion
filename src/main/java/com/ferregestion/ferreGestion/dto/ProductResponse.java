package com.ferregestion.ferreGestion.dto;

import com.ferregestion.ferreGestion.model.Product;

import java.math.BigDecimal;

public record ProductResponse(String productCode, String productName, BigDecimal productPrice, int productStock, String supplierName, String supplierPhoneNumber) {
    public static ProductResponse from(Product product){
        return new ProductResponse(product.getProductCode(), product.getProductName(),product.getProductPrice(), product.getProductStock(), product.getSupplier().getSupplierName(), product.getSupplier().getPhoneNumber());

    }
}

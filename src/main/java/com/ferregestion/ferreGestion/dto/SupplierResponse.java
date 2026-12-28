package com.ferregestion.ferreGestion.dto;

import com.ferregestion.ferreGestion.model.Supplier;

import java.util.UUID;

public record SupplierResponse(UUID id, String supplierName, String supplierPhoneNumber) {
    public static SupplierResponse from(Supplier supplier){
        return new SupplierResponse(supplier.getId(), supplier.getSupplierName(), supplier.getPhoneNumber());
    }
}

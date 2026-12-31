package com.ferregestion.ferreGestion.controller;

import com.ferregestion.ferreGestion.dto.SupplierRequest;
import com.ferregestion.ferreGestion.dto.SupplierResponse;
import com.ferregestion.ferreGestion.model.Supplier;
import com.ferregestion.ferreGestion.service.ProductService;
import com.ferregestion.ferreGestion.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;

    }

    @PostMapping("/proveedores")
    public ResponseEntity<SupplierResponse> create(@Valid @RequestBody SupplierRequest supplierRequest){
       Supplier supplier = supplierService.create(supplierRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(SupplierResponse.from(supplier));
    }
}

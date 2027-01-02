package com.ferregestion.ferreGestion.controller;

import com.ferregestion.ferreGestion.dto.SupplierRequest;
import com.ferregestion.ferreGestion.dto.SupplierResponse;
import com.ferregestion.ferreGestion.dto.SupplierUpdateRequest;
import com.ferregestion.ferreGestion.model.Supplier;
import com.ferregestion.ferreGestion.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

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

    @GetMapping("/proveedores")
    public List<SupplierResponse> findAll() {
        return supplierService.findAll().stream().map(SupplierResponse::from).toList();
    }

    @GetMapping("/proveedores/{id}")
    public ResponseEntity<SupplierResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.of(supplierService.findById(id).map(SupplierResponse::from));
    }

    @PatchMapping("/proveedores/{id}")
    public ResponseEntity<SupplierResponse> update(@PathVariable UUID id,
                                                   @Valid @RequestBody SupplierUpdateRequest request) {
        return ResponseEntity.of(supplierService.update(id, request).map(SupplierResponse::from));
    }

    @DeleteMapping("/proveedores/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        if (!supplierService.delete(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}

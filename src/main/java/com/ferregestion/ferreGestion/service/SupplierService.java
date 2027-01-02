package com.ferregestion.ferreGestion.service;

import com.ferregestion.ferreGestion.dto.SupplierRequest;
import com.ferregestion.ferreGestion.dto.SupplierUpdateRequest;
import com.ferregestion.ferreGestion.model.Supplier;
import com.ferregestion.ferreGestion.repository.ProductRepository;
import com.ferregestion.ferreGestion.repository.SupplierRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;
    private final ProductRepository productRepository;

    public SupplierService(SupplierRepository supplierRepository, ProductRepository productRepository) {
        this.supplierRepository = supplierRepository;
        this.productRepository = productRepository;
    }

    public List<Supplier> findAll() {
        return supplierRepository.findAll();
    }

    public Optional<Supplier> findById(UUID id) {
        return supplierRepository.findById(id);
    }

    public Optional<Supplier> update(UUID id, SupplierUpdateRequest request) {
        Optional<Supplier> found = supplierRepository.findById(id);
        if (found.isEmpty()) {
            return found;
        }
        Supplier supplier = found.get();
        if (request.supplierName() != null) {
            supplier.setSupplierName(request.supplierName());
        }
        if (request.supplierPhoneNumber() != null) {
            supplier.setPhoneNumber(request.supplierPhoneNumber());
        }
        return Optional.of(supplierRepository.save(supplier));
    }

    // Devuelve false si el id no existe. Un proveedor con productos no se borra.
    public boolean delete(UUID id) {
        Optional<Supplier> found = supplierRepository.findById(id);
        if (found.isEmpty()) {
            return false;
        }
        if (productRepository.existsBySupplier_Id(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El proveedor tiene productos");
        }
        supplierRepository.delete(found.get());
        return true;
    }

    public Supplier create(SupplierRequest supplierRequest){
        Supplier supplier = new Supplier();
        supplier.setSupplierName(supplierRequest.supplierName());
        supplier.setPhoneNumber(supplierRequest.supplierPhoneNumber());

        return supplierRepository.save(supplier);
    }

}

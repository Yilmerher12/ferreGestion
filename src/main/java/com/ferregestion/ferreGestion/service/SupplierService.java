package com.ferregestion.ferreGestion.service;

import com.ferregestion.ferreGestion.dto.SupplierRequest;
import com.ferregestion.ferreGestion.model.Supplier;
import com.ferregestion.ferreGestion.repository.SupplierRepository;
import org.springframework.stereotype.Service;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public Supplier create(SupplierRequest supplierRequest){
        Supplier supplier = new Supplier();
        supplier.setSupplierName(supplierRequest.supplierName());
        supplier.setPhoneNumber(supplierRequest.supplierPhoneNumber());

        return supplierRepository.save(supplier);
    }

}

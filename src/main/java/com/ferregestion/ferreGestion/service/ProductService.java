package com.ferregestion.ferreGestion.service;

import com.ferregestion.ferreGestion.model.Product;
import com.ferregestion.ferreGestion.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Optional<Product> findByCode(String code) {
        return productRepository.findByProductCodeWithSupplier(code);
    }
}

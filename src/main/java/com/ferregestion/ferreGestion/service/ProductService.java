package com.ferregestion.ferreGestion.service;

import com.ferregestion.ferreGestion.dto.ProductRequest;
import com.ferregestion.ferreGestion.model.Category;
import com.ferregestion.ferreGestion.model.Product;
import com.ferregestion.ferreGestion.model.Supplier;
import com.ferregestion.ferreGestion.repository.CategoryRepository;
import com.ferregestion.ferreGestion.repository.ProductRepository;
import com.ferregestion.ferreGestion.repository.SupplierRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository,
                          SupplierRepository supplierRepository,
                          CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.supplierRepository = supplierRepository;
        this.categoryRepository = categoryRepository;
    }

    public Optional<Product> findByCode(String code) {
        return productRepository.findByProductCodeWithSupplier(code);
    }

    public List<Product> findAll() {
        return productRepository.findAllWithSupplier();
    }

    public Product create(ProductRequest productRequest) {
        if (productRepository.findByProductCode(productRequest.productCode()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El código ya existe");
        }

        Optional<Supplier> supplier = supplierRepository.findById(productRequest.supplierId());
        if (supplier.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El proveedor no existe");
        }

        List<Category> categories = categoryRepository.findAllById(productRequest.categoryIds());
        if (categories.size() != productRequest.categoryIds().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Alguna categoría no existe");
        }

        Product product = new Product();
        product.setProductCode(productRequest.productCode());
        product.setProductName(productRequest.productName());
        product.setProductPrice(productRequest.productPrice());
        product.setProductStock(productRequest.productStock());
        product.setSupplier(supplier.get());
        product.getCategorySet().addAll(categories);

        return productRepository.save(product);
    }
}

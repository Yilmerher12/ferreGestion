package com.ferregestion.ferreGestion.service;

import com.ferregestion.ferreGestion.dto.ProductRequest;
import com.ferregestion.ferreGestion.dto.ProductUpdateRequest;
import com.ferregestion.ferreGestion.model.Category;
import com.ferregestion.ferreGestion.model.Product;
import com.ferregestion.ferreGestion.model.Supplier;
import com.ferregestion.ferreGestion.repository.CategoryRepository;
import com.ferregestion.ferreGestion.repository.ProductRepository;
import com.ferregestion.ferreGestion.repository.SaleDetailRepository;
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
    private final SaleDetailRepository saleDetailRepository;

    public ProductService(ProductRepository productRepository,
                          SupplierRepository supplierRepository,
                          CategoryRepository categoryRepository,
                          SaleDetailRepository saleDetailRepository) {
        this.productRepository = productRepository;
        this.supplierRepository = supplierRepository;
        this.categoryRepository = categoryRepository;
        this.saleDetailRepository = saleDetailRepository;
    }

    public Optional<Product> findByCode(String code) {
        return productRepository.findByProductCodeWithSupplier(code);
    }

    public List<Product> findAll(boolean active) {
        return productRepository.findAllByActiveWithSupplier(active);
    }

    public Optional<Product> update(String code, ProductUpdateRequest request) {
        Optional<Product> found = productRepository.findByProductCodeWithSupplier(code);
        if (found.isEmpty()) {
            return found;
        }

        Product product = found.get();
        if (request.productName() != null) {
            product.setProductName(request.productName());
        }
        if (request.productPrice() != null) {
            product.setProductPrice(request.productPrice());
        }
        // Se devuelve el objeto ya cargado: la copia que entrega save puede no traer el proveedor.
        productRepository.save(product);
        return found;
    }

    // Devuelve false si el código no existe.
    public boolean delete(String code) {
        Optional<Product> found = productRepository.findByProductCode(code);
        if (found.isEmpty()) {
            return false;
        }

        Product product = found.get();
        if (saleDetailRepository.existsByProduct(product)) {
            product.setActive(false);
            productRepository.save(product);
        } else {
            productRepository.delete(product);
        }
        return true;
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

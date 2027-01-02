package com.ferregestion.ferreGestion.controller;

import com.ferregestion.ferreGestion.dto.ProductRequest;
import com.ferregestion.ferreGestion.dto.ProductResponse;
import com.ferregestion.ferreGestion.dto.ProductUpdateRequest;
import com.ferregestion.ferreGestion.model.Product;
import com.ferregestion.ferreGestion.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;

    }

    @GetMapping("/productos/{productCode}")
    public ResponseEntity<ProductResponse> findByProductCode(
            @PathVariable @Pattern(regexp = "^[A-Z]{4}-\\d{3}$") String productCode
    ){
        Optional<Product> product = productService.findByCode(productCode);
        if(product.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(ProductResponse.from(product.get()));

    }

    @GetMapping("/productos")
    public ResponseEntity<List<ProductResponse>> findAll(
            @RequestParam(defaultValue = "true") boolean active) {
        List<ProductResponse> responses = new ArrayList<>();
        for (Product product : productService.findAll(active)) {
            responses.add(ProductResponse.from(product));
        }
        return ResponseEntity.ok(responses);
    }

    @PatchMapping("/productos/{productCode}")
    public ResponseEntity<ProductResponse> update(
            @PathVariable @Pattern(regexp = "^[A-Z]{4}-\\d{3}$") String productCode, @Valid @RequestBody ProductUpdateRequest request
    ) {
        Optional<Product> product = productService.update(productCode, request);
        if (product.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(ProductResponse.from(product.get()));
    }

    @DeleteMapping("/productos/{productCode}")
    public ResponseEntity<Void> delete(
            @PathVariable @Pattern(regexp = "^[A-Z]{4}-\\d{3}$") String productCode
    ) {
        if (!productService.delete(productCode)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/productos")
    public ResponseEntity<ProductResponse> create(
            @Valid @RequestBody ProductRequest productRequest
    ) {
        Product product = productService.create(productRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(ProductResponse.from(product));
    }
}

package com.ferregestion.ferreGestion.controller;

import com.ferregestion.ferreGestion.dto.CustomerRequest;
import com.ferregestion.ferreGestion.dto.CustomerResponse;
import com.ferregestion.ferreGestion.dto.CustomerUpdateRequest;
import com.ferregestion.ferreGestion.model.Customer;
import com.ferregestion.ferreGestion.service.CustomerService;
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
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/clientes")
    public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CustomerRequest request) {
        Customer customer = customerService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(CustomerResponse.from(customer));
    }

    @GetMapping("/clientes")
    public List<CustomerResponse> findAll() {
        return customerService.findAll().stream().map(CustomerResponse::from).toList();
    }

    @GetMapping("/clientes/{id}")
    public ResponseEntity<CustomerResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.of(customerService.findById(id).map(CustomerResponse::from));
    }

    @PatchMapping("/clientes/{id}")
    public ResponseEntity<CustomerResponse> update(@PathVariable UUID id,
                                                   @Valid @RequestBody CustomerUpdateRequest request) {
        return ResponseEntity.of(customerService.update(id, request).map(CustomerResponse::from));
    }

    @DeleteMapping("/clientes/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        if (!customerService.delete(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}

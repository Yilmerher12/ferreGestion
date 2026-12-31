package com.ferregestion.ferreGestion.service;

import com.ferregestion.ferreGestion.dto.CustomerRequest;
import com.ferregestion.ferreGestion.dto.CustomerUpdateRequest;
import com.ferregestion.ferreGestion.model.Customer;
import com.ferregestion.ferreGestion.repository.CreditAccountRepository;
import com.ferregestion.ferreGestion.repository.CustomerRepository;
import com.ferregestion.ferreGestion.repository.SaleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final SaleRepository saleRepository;
    private final CreditAccountRepository creditAccountRepository;

    public CustomerService(CustomerRepository customerRepository,
                           SaleRepository saleRepository,
                           CreditAccountRepository creditAccountRepository) {
        this.customerRepository = customerRepository;
        this.saleRepository = saleRepository;
        this.creditAccountRepository = creditAccountRepository;
    }

    public Customer create(CustomerRequest request) {
        Customer customer = new Customer();
        customer.setCustomerName(request.customerName());
        customer.setCustomerPhone(request.customerPhone());
        return customerRepository.save(customer);
    }

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Optional<Customer> findById(UUID id) {
        return customerRepository.findById(id);
    }

    public Optional<Customer> update(UUID id, CustomerUpdateRequest request) {
        Optional<Customer> found = customerRepository.findById(id);
        if (found.isEmpty()) {
            return found;
        }
        Customer customer = found.get();
        if (request.customerName() != null) {
            customer.setCustomerName(request.customerName());
        }
        if (request.customerPhone() != null) {
            customer.setCustomerPhone(request.customerPhone());
        }
        return Optional.of(customerRepository.save(customer));
    }

    // Devuelve false si el id no existe. Un cliente con ventas o cuenta de fiado no se borra.
    public boolean delete(UUID id) {
        Optional<Customer> found = customerRepository.findById(id);
        if (found.isEmpty()) {
            return false;
        }
        if (saleRepository.existsByCustomer_Id(id) || creditAccountRepository.existsByCustomer_Id(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El cliente tiene ventas o cuenta de fiado");
        }
        customerRepository.delete(found.get());
        return true;
    }
}

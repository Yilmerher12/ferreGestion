package com.ferregestion.ferreGestion.dto;

import com.ferregestion.ferreGestion.model.Customer;

import java.util.UUID;

public record CustomerResponse(UUID id, String customerName, String customerPhone) {

    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getCustomerName(), customer.getCustomerPhone());
    }
}

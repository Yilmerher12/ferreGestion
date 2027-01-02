package com.ferregestion.ferreGestion.repository;

import com.ferregestion.ferreGestion.model.Sale;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SaleRepository extends JpaRepository<Sale, UUID> {

    boolean existsByCustomer_Id(UUID customerId);
}

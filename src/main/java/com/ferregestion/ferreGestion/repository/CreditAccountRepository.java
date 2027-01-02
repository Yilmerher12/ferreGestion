package com.ferregestion.ferreGestion.repository;

import com.ferregestion.ferreGestion.model.CreditAccount;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CreditAccountRepository extends JpaRepository<CreditAccount, UUID> {

    boolean existsByCustomer_Id(UUID customerId);
}

package com.ferregestion.ferreGestion.repository;

import com.ferregestion.ferreGestion.model.Product;
import com.ferregestion.ferreGestion.model.SaleDetail;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SaleDetailRepository extends JpaRepository<SaleDetail, UUID> {

    boolean existsByProduct(Product product);
}

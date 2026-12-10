package com.ferregestion.ferreGestion.repository;

import com.ferregestion.ferreGestion.model.Product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    Optional<Product> findByProductCode(String productCode);

    List<Product> findAllByProductStockLessThan(int minimum);

    // Otra forma de generar la misma consulta (Se mantiene por práctica)
    @Query("SELECT p FROM Product p WHERE p.productStock < :minimum")
    List<Product> findLowStockProducts(@Param("minimum") int minimum);

}

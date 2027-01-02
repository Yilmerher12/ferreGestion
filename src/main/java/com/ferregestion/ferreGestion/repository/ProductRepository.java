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

    // Trae el proveedor en la misma consulta para poder leerlo con la sesión cerrada.
    @Query("""
            SELECT p FROM Product p
            JOIN FETCH p.supplier
            WHERE p.productCode = :code
            """)
    Optional<Product> findByProductCodeWithSupplier(@Param("code") String code);

    List<Product> findAllByProductStockLessThan(int minimum);

    // ¿Algún producto usa esta categoría? Spring Data arma la consulta desde el nombre.
    boolean existsByCategorySet_Id(UUID categoryId);

    // ¿Algún producto (activo o no) es de este proveedor?
    boolean existsBySupplier_Id(UUID supplierId);

    // Lista completa con el proveedor cargado: evita el error LAZY y las N+1 consultas.
    @Query("SELECT p FROM Product p JOIN FETCH p.supplier WHERE p.active = :active")
    List<Product> findAllByActiveWithSupplier(@Param("active") boolean active);

    // Otra forma de generar la misma consulta (Se mantiene por práctica)
    @Query("SELECT p FROM Product p WHERE p.productStock < :minimum")
    List<Product> findLowStockProducts(@Param("minimum") int minimum);

}

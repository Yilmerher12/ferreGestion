package com.ferregestion.ferreGestion.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "productos")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "codigo_producto", unique = true, nullable = false, length = 8)
    private String productCode;

    @Column(name = "nombre_producto", nullable = false, length = 100)
    private String productName;

    @Column(name = "precio_producto", nullable = false, precision = 12, scale = 2)
    private BigDecimal productPrice;

    @Column(name = "stock_producto", nullable = false)
    private int productStock;

    // Falso cuando el producto se retira pero tiene ventas en el historial.
    @Column(name = "activo", nullable = false)
    private boolean active = true;

    // Todo producto tiene un proveedor. Sin cascade: el proveedor existe por su cuenta.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id", nullable = false)
    private Supplier supplier;

    // Lado propietario: escribe la tabla intermedia productos_categorias.
    @ManyToMany
    @JoinTable(
            name = "productos_categorias",
            joinColumns = @JoinColumn(name = "producto_id"),
            inverseJoinColumns = @JoinColumn(name = "categoria_id")
    )
    private Set<Category> categorySet = new HashSet<>();

    public Product() {
    }

    public UUID getId() {
        return id;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(BigDecimal productPrice) {
        this.productPrice = productPrice;
    }

    public int getProductStock() {
        return productStock;
    }

    public void setProductStock(int productStock) {
        this.productStock = productStock;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public Set<Category> getCategorySet() {
        return categorySet;
    }
}

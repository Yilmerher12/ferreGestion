package com.ferregestion.ferreGestion.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "detalles_venta")
public class SaleDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "cantidad", nullable = false)
    private int quantity;

    // Precio unitario copiado de Product al momento de la venta.
    @Column(name = "precio_momento", nullable = false, precision = 12, scale = 2)
    private BigDecimal momentPrice;

    // Sin cascade: el producto existe por su cuenta.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Product product;

    // Lado propietario hacia Sale: aquí se escribe venta_id.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venta_id", nullable = false)
    private Sale sale;

    public SaleDetail() {
    }

    public UUID getId() {
        return id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getMomentPrice() {
        return momentPrice;
    }

    public void setMomentPrice(BigDecimal momentPrice) {
        this.momentPrice = momentPrice;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Sale getSale() {
        return sale;
    }

    public void setSale(Sale sale) {
        this.sale = sale;
    }
}

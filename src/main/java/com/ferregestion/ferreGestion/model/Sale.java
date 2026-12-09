package com.ferregestion.ferreGestion.model;

import com.ferregestion.ferreGestion.model.enums.SaleState;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "ventas")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SaleState saleState;

    @Column(nullable = false)
    private LocalDateTime saleDate;

    // Sin nullable = false: las ventas al contado no tienen cliente registrado.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Customer customer;

    // Lado inverso. Con cascade: los detalles pertenecen a la venta y no existen sin ella.
    @OneToMany(mappedBy = "sale", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private List<SaleDetail> detailList = new ArrayList<>();

    public Sale() {
    }

    public UUID getId() {
        return id;
    }

    public SaleState getSaleState() {
        return saleState;
    }

    public void setSaleState(SaleState saleState) {
        this.saleState = saleState;
    }

    public LocalDateTime getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDateTime saleDate) {
        this.saleDate = saleDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<SaleDetail> getDetailList() {
        return detailList;
    }
}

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
    @Column(name = "estado_venta", nullable = false)
    private SaleState saleState;

    @Column(name = "fecha_venta", nullable = false)
    private LocalDateTime saleDate;

    // Sin nullable = false: las ventas al contado no tienen cliente registrado.
    // LAZY: el cliente se trae con JOIN FETCH en las consultas que lo necesiten.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Customer customer;

    // Lado inverso. Con cascade PERSIST y MERGE: los detalles pertenecen a la venta.
    // Sin REMOVE: las ventas no se borran, se anulan (SaleState.ANULADA).
    @OneToMany(mappedBy = "sale", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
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

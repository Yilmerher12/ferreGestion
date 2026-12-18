package com.ferregestion.ferreGestion.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "cuentas_fiado")
public class CreditAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "saldo", nullable = false, precision = 12, scale = 2)
    private BigDecimal balance;

    // Lado propietario: la clave foránea está aquí, y es única (uno a uno).
    // LAZY: el cliente se trae con JOIN FETCH en las consultas que lo necesiten.
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", unique = true, nullable = false)
    private Customer customer;

    public CreditAccount() {
    }

    public UUID getId() {
        return id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

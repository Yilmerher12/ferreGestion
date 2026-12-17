package com.ferregestion.ferreGestion.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "clientes")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nombre_cliente", nullable = false)
    private String customerName;

    @Column(name = "telefono_cliente", nullable = false, length = 15)
    private String customerPhone;

    // Lado inverso. Sin cascade: una deuda registrada no debe borrarse sola.
    @OneToOne(mappedBy = "customer")
    private CreditAccount creditAccount;

    // Lado inverso. Sin cascade: las ventas son registros contables independientes.
    @OneToMany(mappedBy = "customer")
    private List<Sale> saleList = new ArrayList<>();

    public Customer() {
    }

    public UUID getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public CreditAccount getCreditAccount() {
        return creditAccount;
    }

    public void setCreditAccount(CreditAccount creditAccount) {
        this.creditAccount = creditAccount;
    }

    public List<Sale> getSaleList() {
        return saleList;
    }
}

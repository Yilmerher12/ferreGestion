package com.ferregestion.ferreGestion.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "proveedores")
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nombre_proveedor", nullable = false, unique = true)
    private String supplierName;

    @Column(name = "telefono_proveedor", nullable = false, length = 15)
    private String phoneNumber;

    // Lado inverso. Sin cascade: borrar un proveedor no debe borrar sus productos.
    @OneToMany(mappedBy = "supplier")
    private List<Product> productList = new ArrayList<>();

    public Supplier() {
    }

    public UUID getId() {
        return id;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<Product> getProductList() {
        return productList;
    }
}

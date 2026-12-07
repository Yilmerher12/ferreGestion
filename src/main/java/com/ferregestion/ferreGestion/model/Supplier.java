package com.ferregestion.ferreGestion.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "proveedores")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String supplierName;

    @Column(nullable = false, length = 15)
    private String phoneNumber;


    public Supplier(){
    }

}

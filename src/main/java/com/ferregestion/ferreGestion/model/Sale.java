package com.ferregestion.ferreGestion.model;
import com.ferregestion.ferreGestion.model.enums.SaleState;
import jakarta.persistence.*;

import java.time.LocalDateTime;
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

    public Sale() {
    }
}
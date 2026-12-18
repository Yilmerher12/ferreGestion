package com.ferregestion.ferreGestion.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "categorias")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nombre_categoria", nullable = false, unique = true, length = 50)
    private String categoryName;

    // Lado inverso: la relación la escribe Product.categorySet
    @ManyToMany(mappedBy = "categorySet")
    private Set<Product> productSet = new HashSet<>();

    public Category() {
    }

    public UUID getId() {
        return id;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Set<Product> getProductSet() {
        return productSet;
    }
}

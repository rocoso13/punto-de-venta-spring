package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@Entity
@Table(name = "sale_items")
public class SaleItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sale_id", nullable = false)
    @ToString.Exclude // <-- AÑADE ESTA LÍNEA
    @EqualsAndHashCode.Exclude // <-- AÑADE ESTA LÍNEA TAMBIÉN (BUENA PRÁCTICA)
    @JsonBackReference // 2. AÑADIR ESTA ANOTACIÓN
    private Sale sale;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private int quantity;
    private double priceAtSale;
}

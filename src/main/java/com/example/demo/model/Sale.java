package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Data
@Entity
@Table(name = "sales")
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime date;
    private double total;
    private String paymentMethod;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude // <-- AÑADE ESTA LÍNEA
    @EqualsAndHashCode.Exclude // <-- AÑADE ESTA LÍNEA TAMBIÉN (BUENA PRÁCTICA)
    @JsonManagedReference // 2. AÑADIR ESTA ANOTACIÓN
    private List<SaleItem> items;
}
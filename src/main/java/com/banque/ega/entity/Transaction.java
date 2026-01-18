package com.banque.ega.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // "VERSEMENT", "RETRAIT", "VIREMENT"
    private Double montant;
    private LocalDateTime dateHeure;

    @ManyToOne
    private Compte compteSource;

    @ManyToOne
    private Compte compteDestination; // Pour les virements
}
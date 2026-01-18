package com.banque.ega.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true) // Le numéro est unique [cite: 16]
    private String numeroCompte;

    private String typeCompte;
    private LocalDate dateCreation;
    private Double solde;

    @ManyToOne
    private Client proprietaire;
}
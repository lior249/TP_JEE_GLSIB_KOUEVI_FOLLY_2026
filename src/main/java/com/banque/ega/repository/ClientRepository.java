package com.banque.ega.repository;

import com.banque.ega.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
    // Spring crée automatiquement les requêtes SQL ici
}
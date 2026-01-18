package com.banque.ega.service;

import com.banque.ega.entity.Compte;
import com.banque.ega.entity.Transaction;
import com.banque.ega.repository.CompteRepository;
import com.banque.ega.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CompteService {

    @Autowired
    private CompteRepository compteRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // Créer un compte
    public Compte createCompte(Compte compte) {
        compte.setDateCreation(LocalDate.now());
        compte.setSolde(0.0);
        return compteRepository.save(compte);
    }

    public List<Compte> getAllComptes() {
        return compteRepository.findAll();
    }

    // Opération de Versement
    @Transactional
    public void versement(String numeroCompte, Double montant) {
        Compte compte = compteRepository.findByNumeroCompte(numeroCompte)
                .orElseThrow(() -> new RuntimeException("Compte introuvable"));

        compte.setSolde(compte.getSolde() + montant);
        compteRepository.save(compte);

        // Enregistrer la transaction
        saveTransaction(compte, null, montant, "VERSEMENT");
    }

    // Opération de Retrait
    @Transactional
    public void retrait(String numeroCompte, Double montant) {
        Compte compte = compteRepository.findByNumeroCompte(numeroCompte)
                .orElseThrow(() -> new RuntimeException("Compte introuvable"));

        if (compte.getSolde() < montant) {
            throw new RuntimeException("Solde insuffisant");
        }

        compte.setSolde(compte.getSolde() - montant);
        compteRepository.save(compte);

        saveTransaction(compte, null, montant, "RETRAIT");
    }

    // Opération de Virement
    @Transactional
    public void virement(String sourceNum, String destNum, Double montant) {
        // On retire de la source
        retrait(sourceNum, montant);

        // On ajoute à la destination
        Compte dest = compteRepository.findByNumeroCompte(destNum)
                .orElseThrow(() -> new RuntimeException("Compte destination introuvable"));
        dest.setSolde(dest.getSolde() + montant);
        compteRepository.save(dest);

        // On corrige l'historique pour dire que c'est un virement
        // (Note: pour faire simple on laisse les traces de retrait/versement ou on ajoute une spécifique)
        // Ici on va ajouter une trace spécifique Virement pour la source
        Compte source = compteRepository.findByNumeroCompte(sourceNum).get();
        saveTransaction(source, dest, montant, "VIREMENT");
    }

    // Historique
    public List<Transaction> getHistorique(Long compteId) {
        return transactionRepository.findByCompteSourceId(compteId);
    }

    private void saveTransaction(Compte source, Compte dest, Double montant, String type) {
        Transaction t = new Transaction();
        t.setCompteSource(source);
        t.setCompteDestination(dest);
        t.setMontant(montant);
        t.setType(type);
        t.setDateHeure(LocalDateTime.now());
        transactionRepository.save(t);
    }
}
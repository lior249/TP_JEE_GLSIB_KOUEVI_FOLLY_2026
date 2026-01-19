package com.banque.ega.controller;

import com.banque.ega.entity.Compte;
import com.banque.ega.entity.Transaction;
import com.banque.ega.service.CompteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/comptes")
@CrossOrigin("*")
public class CompteController {

    @Autowired
    private CompteService compteService;

    // Créer un compte
    @PostMapping
    public Compte createCompte(@RequestBody Compte compte) {
        return compteService.createCompte(compte);
    }

    // Lister les comptes
    @GetMapping
    public List<Compte> getAllComptes() {
        return compteService.getAllComptes();
    }

    // Versement (On attend un JSON avec "numero" et "montant")
    @PostMapping("/versement")
    public void versement(@RequestBody Map<String, Object> params) {
        String numero = (String) params.get("numero");
        Double montant = Double.valueOf(params.get("montant").toString());
        compteService.versement(numero, montant);
    }

    // Retrait
    @PostMapping("/retrait")
    public void retrait(@RequestBody Map<String, Object> params) {
        String numero = (String) params.get("numero");
        Double montant = Double.valueOf(params.get("montant").toString());
        compteService.retrait(numero, montant);
    }

    // Virement
    @PostMapping("/virement")
    public void virement(@RequestBody Map<String, Object> params) {
        String source = (String) params.get("source");
        String destination = (String) params.get("destination");
        Double montant = Double.valueOf(params.get("montant").toString());
        compteService.virement(source, destination, montant);
    }

    // Historique des transactions d'un compte
    @GetMapping("/{id}/transactions")
    public List<Transaction> getHistorique(@PathVariable Long id) {
        return compteService.getHistorique(id);
    }

    // Télécharger le Relevé PDF
    @GetMapping("/{numero}/releve")
    public ResponseEntity<InputStreamResource> telechargerReleve(@PathVariable String numero) {
        var pdf = compteService.generateRelevePdf(numero);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "inline; filename=releve_" + numero + ".pdf");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(pdf));
    }
}

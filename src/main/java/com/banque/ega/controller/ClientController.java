package com.banque.ega.controller;

import com.banque.ega.entity.Client;
import com.banque.ega.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin("*") // Autorise tout le monde à se connecter (utile pour le frontend plus tard)
public class ClientController {

    @Autowired
    private ClientService clientService;

    // URL: POST http://localhost:8080/api/clients
    @PostMapping
    public Client createClient(@RequestBody Client client) {
        return clientService.saveClient(client);
    }

    // URL: GET http://localhost:8080/api/clients
    @GetMapping
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }
}

package com.banque.ega.service;

import com.banque.ega.entity.Client;
import com.banque.ega.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    // Créer ou modifier un client
    public Client saveClient(Client client) {
        return clientRepository.save(client);
    }

    // Liste de tous les clients
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }
}
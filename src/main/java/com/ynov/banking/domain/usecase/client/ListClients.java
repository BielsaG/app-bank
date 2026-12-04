package com.ynov.banking.domain.usecase.client;

import com.ynov.banking.domain.model.Client;
import com.ynov.banking.domain.port.ClientRepository;

import java.util.List;

public class ListClients {
    private final ClientRepository clientRepository;

    public ListClients(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }
}

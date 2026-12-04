package com.ynov.banking.domain.usecase.client;

import com.ynov.banking.domain.exception.ClientAlreadyExistsException;
import com.ynov.banking.domain.model.Client;
import com.ynov.banking.domain.port.ClientRepository;

public class CreateClient {
    private final ClientRepository clientRepository;

    public CreateClient(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client create(String firstName, String lastName) {
        boolean isExist = clientRepository.existBy(firstName, lastName);

        if (isExist) {
            throw new ClientAlreadyExistsException(
                    "Le client " + lastName + " " + firstName + " existe déjà"
            );
        }

        Client client = Client.createClient(firstName, lastName);
        clientRepository.save(client);
        return client;
    }
}

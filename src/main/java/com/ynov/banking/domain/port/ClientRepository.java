package com.ynov.banking.domain.port;

import com.ynov.banking.domain.model.Client;

import java.util.List;

public interface ClientRepository{

    List<Client> findAll();

    void save(Client client);

    boolean existBy(String firstName, String lastName);

    boolean existById(String id);

}

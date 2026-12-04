package com.ynov.banking.domain.exception;

public class ClientNotFoundException extends RuntimeException {

    public ClientNotFoundException(String id) {
        super("Client non trouvé avec l'id: " + id);
    }
}

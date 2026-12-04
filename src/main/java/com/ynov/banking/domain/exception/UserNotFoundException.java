package com.ynov.banking.domain.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String login) {
        super("Utilisateur introuvable : " + login);
    }
}

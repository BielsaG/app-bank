package com.ynov.banking.domain.exception;

public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String login) {
        super("Un utilisateur est déjà existant : " + login);
    }
}

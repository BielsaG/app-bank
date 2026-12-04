package com.ynov.banking.domain.model;

import com.github.f4b6a3.ulid.Ulid;
import com.github.f4b6a3.ulid.UlidCreator;

public record User(Ulid id, String login, String password, String clientId) {

    public User {
        if (login == null || login.isBlank()) {
            throw new IllegalArgumentException("Le login est obligatoire");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Le mot de passe est obligatoire");
        }
        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException("Le client associé est obligatoire");
        }
    }

    public static User createUser(String login, String password, String clientId) {
        return new User(UlidCreator.getUlid(), login, password, clientId);
    }
}

package com.ynov.banking.domain.model;

import com.github.f4b6a3.ulid.Ulid;
import com.github.f4b6a3.ulid.UlidCreator;

public record Account(Ulid id, String clientId, String name, AccountType type, long balance) {

    public Account {
        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException("Le client propriétaire est obligatoire");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom du compte est obligatoire");
        }
        if (type == null) {
            throw new IllegalArgumentException("Le type de compte est obligatoire");
        }
    }

    public static Account createAccount(String clientId, String name, AccountType type, long balance) {
        return new Account(UlidCreator.getUlid(), clientId, name, type, balance);
    }
}

package com.ynov.banking.domain.model;

import com.github.f4b6a3.ulid.Ulid;
import com.github.f4b6a3.ulid.UlidCreator;

public record Client(Ulid id, String firstname, String lastname) {

    public Client {
        if (firstname == null || firstname.isBlank()) {
            throw new IllegalArgumentException("Le prénom est obligatoire");
        }
        if (lastname == null || lastname.isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }
    }

    public static Client createClient(String firstname, String lastname) {
        return new Client(UlidCreator.getUlid(), firstname, lastname);
    }
}

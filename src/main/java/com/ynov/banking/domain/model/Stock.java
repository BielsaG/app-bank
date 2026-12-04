package com.ynov.banking.domain.model;

import com.github.f4b6a3.ulid.Ulid;

public record Stock(Ulid id, String symbol, String name, long price, String currency, double variation) {

    public Stock {
        if (symbol == null || symbol.isBlank()) {
            throw new IllegalArgumentException("Le symbole de l'action est obligatoire");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom de l'action est obligatoire");
        }
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("La devise est obligatoire");
        }
    }
}

package com.ynov.banking.infrastructure.driving.rest.dto.account;

import com.ynov.banking.domain.model.Account;
import com.ynov.banking.domain.model.AccountType;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Représentation d'un compte bancaire")
public record AccountDTO(
        @Schema(description = "Identifiant unique du compte (ULID)", example = "01ARZ3NDEKTSV4RRFFQ69G5FAV")
        String id,

        @Schema(description = "Nom du compte", example = "Compte courant principal")
        String name,

        @Schema(description = "Type de compte", example = "COURANT")
        AccountType type,

        @Schema(description = "Solde du compte en centimes", example = "150000")
        long balance) {
    public static AccountDTO convertToDto(Account account) {
        return new AccountDTO(
                account.id().toString(),
                account.name(),
                account.type(),
                account.balance()
        );
    }
}

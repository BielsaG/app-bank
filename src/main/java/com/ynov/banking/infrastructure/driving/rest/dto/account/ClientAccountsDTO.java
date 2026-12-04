package com.ynov.banking.infrastructure.driving.rest.dto.account;

import com.ynov.banking.domain.model.Account;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Les comptes d'un client")
public record ClientAccountsDTO(
        @Schema(description = "Identifiant du client (ULID)", example = "01ARZ3NDEKTSV4RRFFQ69G5FAV")
        String clientId,

        @Schema(description = "Liste des comptes du client")
        List<AccountDTO> accounts) {

    public static ClientAccountsDTO of(String clientId, List<Account> accounts) {
        return new ClientAccountsDTO(
                clientId,
                accounts.stream()
                        .map(AccountDTO::convertToDto)
                        .toList()
        );
    }
}

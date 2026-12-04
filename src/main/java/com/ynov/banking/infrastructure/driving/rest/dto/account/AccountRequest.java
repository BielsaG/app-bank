package com.ynov.banking.infrastructure.driving.rest.dto.account;

import com.ynov.banking.domain.model.AccountType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Schema(description = "Requête de création ou de mise à jour d'un compte bancaire")
public record AccountRequest(
        @Schema(description = "Nom du compte", example = "Compte courant principal")
        @NotBlank(message = "name is required")
        String name,

        @Schema(description = "Type de compte", example = "COURANT")
        @NotNull(message = "type is required")
        AccountType type,

        @Schema(description = "Solde du compte en centimes", example = "150000")
        @NotNull(message = "balance is required")
        @PositiveOrZero(message = "balance must be zero or positive")
        Long balance) {
}

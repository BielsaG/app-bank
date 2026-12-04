package com.ynov.banking.infrastructure.driving.rest.dto.client;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Requête de création d'un client")
public record CreateClientRequest(
        @Schema(description = "Prénom du client", example = "Jean")
        @NotBlank(message = "firstName is required")
        String firstName,

        @Schema(description = "Nom de famille du client", example = "Dupont")
        @NotBlank(message = "lastName is required")
        String lastName) {
}

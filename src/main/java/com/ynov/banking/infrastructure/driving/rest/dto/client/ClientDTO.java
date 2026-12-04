package com.ynov.banking.infrastructure.driving.rest.dto.client;

import com.ynov.banking.domain.model.Client;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Représentation d'un client")
public record ClientDTO(
        @Schema(description = "Identifiant unique du client (ULID)", example = "01ARZ3NDEKTSV4RRFFQ69G5FAV")
        String id,

        @Schema(description = "Prénom du client", example = "Jean")
        String firstname,

        @Schema(description = "Nom de famille du client", example = "Dupont")
        String lastname) {
    public static ClientDTO convertToDto(Client client) {
        return new ClientDTO(client.id().toString(), client.firstname(), client.lastname());
    }
}

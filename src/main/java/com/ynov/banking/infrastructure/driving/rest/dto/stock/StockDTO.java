package com.ynov.banking.infrastructure.driving.rest.dto.stock;

import com.ynov.banking.domain.model.Stock;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Représentation d'un cours de bourse")
public record StockDTO(
        @Schema(description = "Identifiant unique de l'action (ULID)", example = "01ARZ3NDEKTSV4RRFFQ69G5FAV")
        String id,

        @Schema(description = "Symbole boursier", example = "AAPL")
        String symbol,

        @Schema(description = "Nom de l'entreprise", example = "Apple Inc.")
        String name,

        @Schema(description = "Cours de l'action en centimes", example = "18950")
        long price,

        @Schema(description = "Devise du cours", example = "USD")
        String currency,

        @Schema(description = "Variation du jour en pourcentage", example = "1.24")
        double variation) {
    public static StockDTO convertToDto(Stock stock) {
        return new StockDTO(
                stock.id().toString(),
                stock.symbol(),
                stock.name(),
                stock.price(),
                stock.currency(),
                stock.variation()
        );
    }
}

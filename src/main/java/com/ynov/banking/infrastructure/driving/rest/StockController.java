package com.ynov.banking.infrastructure.driving.rest;

import com.ynov.banking.domain.usecase.stock.ListStocks;
import com.ynov.banking.infrastructure.driving.rest.dto.stock.StockDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@Tag(name = "Stocks", description = "Consultation des cours de bourse")
@RequiredArgsConstructor
public class StockController {

    private final ListStocks listStocks;

    @GetMapping
    @Operation(summary = "Liste les cours de bourse")
    @ApiResponse(responseCode = "200", description = "Liste des cours de la bourse")
    @ApiResponse(responseCode = "401", description = "Token manquant ou invalide")
    public List<StockDTO> getStocks() {
        return listStocks.findAll().stream()
                .map(StockDTO::convertToDto)
                .toList();
    }
}

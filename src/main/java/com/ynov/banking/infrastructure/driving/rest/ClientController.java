package com.ynov.banking.infrastructure.driving.rest;

import com.ynov.banking.domain.usecase.client.CreateClient;
import com.ynov.banking.domain.usecase.client.ListClients;
import com.ynov.banking.infrastructure.driving.rest.dto.client.ClientDTO;
import com.ynov.banking.infrastructure.driving.rest.dto.client.CreateClientRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@Tag(name = "Clients", description = "Gestion des clients de la banque")
@RequiredArgsConstructor
public class ClientController {

    private final ListClients listClients;

    private final CreateClient createClient;

    @GetMapping
    @Operation(summary = "Liste tous les clients")
    @ApiResponse(responseCode = "200", description = "Liste des clients")
    public List<ClientDTO> getAllClient() {
        return listClients.findAll().stream()
                .map(ClientDTO::convertToDto)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un client")
    @ApiResponse(responseCode = "201", description = "Client créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "409", description = "Client déjà existant")
    public void createClient(@Valid @RequestBody CreateClientRequest request) {
        createClient.create(request.firstName(), request.lastName());
    }
}

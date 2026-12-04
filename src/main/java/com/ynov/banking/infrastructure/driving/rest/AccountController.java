package com.ynov.banking.infrastructure.driving.rest;

import com.ynov.banking.domain.usecase.account.CreateAccount;
import com.ynov.banking.domain.usecase.account.ListAccounts;
import com.ynov.banking.infrastructure.driving.rest.dto.account.AccountRequest;
import com.ynov.banking.infrastructure.driving.rest.dto.account.ClientAccountsDTO;
import com.ynov.banking.infrastructure.driving.rest.security.Principal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@Tag(name = "Accounts", description = "Gestion des comptes bancaires")
@RequiredArgsConstructor
public class AccountController {

    private final CreateAccount createAccount;

    private final ListAccounts listAccounts;

    @GetMapping
    @Operation(summary = "Liste les comptes du client connecté")
    @ApiResponse(responseCode = "200", description = "Liste des comptes du client")
    @ApiResponse(responseCode = "401", description = "Token manquant ou invalide")
    public ClientAccountsDTO getMyAccounts(@AuthenticationPrincipal Principal principal) {
        String clientId = principal.clientId();
        return ClientAccountsDTO.of(clientId, listAccounts.findByClientId(clientId));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un compte pour le client connecté")
    @ApiResponse(responseCode = "201", description = "Compte créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "401", description = "Token manquant ou invalide")
    public void createAccount(@AuthenticationPrincipal Principal principal, @Valid @RequestBody AccountRequest request) {
        createAccount.create(principal.clientId(), request.name(), request.type(), request.balance());
    }
}

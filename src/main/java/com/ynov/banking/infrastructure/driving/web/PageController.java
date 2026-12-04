package com.ynov.banking.infrastructure.driving.web;

import com.ynov.banking.domain.model.AccountType;
import com.ynov.banking.domain.usecase.client.CreateClient;
import com.ynov.banking.domain.usecase.client.ListClients;
import com.ynov.banking.infrastructure.driving.rest.dto.client.ClientDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@AllArgsConstructor
public class PageController {

    private final ListClients listClients;

    private final CreateClient createClient;

    @GetMapping({"/", "/index"})
    public String clientsPage(Model model) {
        List<ClientDTO> clients = listClients.findAll().stream()
                .map(ClientDTO::convertToDto)
                .toList();

        model.addAttribute("clients", clients);
        return "index";
    }

    @PostMapping("/clients")
    public String createClient(@RequestParam String firstname, @RequestParam String lastname) {
        createClient.create(firstname, lastname);
        return "redirect:/";
    }

    @GetMapping("/clients/{id}")
    public String accountsPage(Model model, @PathVariable String id) {
        model.addAttribute("clientId", id);
        model.addAttribute("types", AccountType.values());
        return "accounts";
    }

    @GetMapping("/stocks")
    public String stocksPage() {
        return "stocks";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }
}

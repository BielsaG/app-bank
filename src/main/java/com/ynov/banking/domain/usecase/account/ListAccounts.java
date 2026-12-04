package com.ynov.banking.domain.usecase.account;

import com.ynov.banking.domain.exception.ClientNotFoundException;
import com.ynov.banking.domain.model.Account;
import com.ynov.banking.domain.port.AccountRepository;
import com.ynov.banking.domain.port.ClientRepository;

import java.util.List;

public class ListAccounts {
    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;

    public ListAccounts(AccountRepository accountRepository, ClientRepository clientRepository) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public List<Account> findByClientId(String clientId) {
        if (!clientRepository.existById(clientId)) {
            throw new ClientNotFoundException(clientId);
        }
        return accountRepository.findByClientId(clientId);
    }
}

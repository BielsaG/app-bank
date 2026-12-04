package com.ynov.banking.domain.usecase.account;

import com.ynov.banking.domain.exception.ClientNotFoundException;
import com.ynov.banking.domain.model.Account;
import com.ynov.banking.domain.model.AccountType;
import com.ynov.banking.domain.port.AccountRepository;
import com.ynov.banking.domain.port.ClientRepository;

public class CreateAccount {
    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;

    public CreateAccount(AccountRepository accountRepository, ClientRepository clientRepository) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public void create(String clientId, String name, AccountType type, long balance) {
        boolean clientExist = clientRepository.existById(clientId);

        if (!clientExist) {
            throw new ClientNotFoundException(clientId);
        }

        accountRepository.save(Account.createAccount(clientId, name, type, balance));
    }
}

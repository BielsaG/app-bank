package com.ynov.banking.infrastructure.application.config;

import com.ynov.banking.domain.port.AccountRepository;
import com.ynov.banking.domain.port.ClientRepository;
import com.ynov.banking.domain.port.StockRepository;
import com.ynov.banking.domain.port.UserRepository;
import com.ynov.banking.domain.usecase.account.CreateAccount;
import com.ynov.banking.domain.usecase.account.ListAccounts;
import com.ynov.banking.domain.usecase.client.CreateClient;
import com.ynov.banking.domain.usecase.client.ListClients;
import com.ynov.banking.domain.usecase.stock.ListStocks;
import com.ynov.banking.domain.usecase.user.CreateUser;
import com.ynov.banking.domain.usecase.user.FindUser;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfiguration {

    @Bean
    public ListClients listClients(ClientRepository clientRepository) {
        return new ListClients(clientRepository);
    }

    @Bean
    public CreateClient createClient(ClientRepository clientRepository) {
        return new CreateClient(clientRepository);
    }

    @Bean
    public ListAccounts listAccounts(AccountRepository accountRepository, ClientRepository clientRepository) {
        return new ListAccounts(accountRepository, clientRepository);
    }

    @Bean
    public CreateAccount createAccount(AccountRepository accountRepository, ClientRepository clientRepository) {
        return new CreateAccount(accountRepository, clientRepository);
    }

    @Bean
    public ListStocks listStocks(StockRepository stockRepository) {
        return new ListStocks(stockRepository);
    }

    @Bean
    public CreateUser createUser(UserRepository userRepository) {

        return new CreateUser(userRepository);
    }

    @Bean
    public FindUser findUser(UserRepository userRepository) {

        return new FindUser(userRepository);
    }
}

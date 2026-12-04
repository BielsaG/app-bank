package com.ynov.banking.domain.port;

import com.ynov.banking.domain.model.Account;

import java.util.List;

public interface AccountRepository {

    void save(Account account);

    List<Account> findByClientId(String clientId);

}

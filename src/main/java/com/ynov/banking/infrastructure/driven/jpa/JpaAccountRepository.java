package com.ynov.banking.infrastructure.driven.jpa;

import com.github.f4b6a3.ulid.Ulid;
import com.ynov.banking.domain.model.Account;
import com.ynov.banking.domain.port.AccountRepository;
import com.ynov.banking.infrastructure.driven.jpa.entity.AccountEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JpaAccountRepository implements AccountRepository {

    private final JpaAccountSpringRepository jpaAccountSpringRepository;

    public JpaAccountRepository(JpaAccountSpringRepository jpaAccountSpringRepository) {
        this.jpaAccountSpringRepository = jpaAccountSpringRepository;
    }

    @Override
    public void save(Account account) {
        AccountEntity entity = new AccountEntity(
                account.id().toString(),
                account.clientId(),
                account.name(),
                account.type(),
                account.balance()
        );
        jpaAccountSpringRepository.save(entity);
    }

    @Override
    public List<Account> findByClientId(String clientId) {
        return jpaAccountSpringRepository.findByClientId(clientId).stream()
                .map(JpaAccountRepository::toDomain)
                .toList();
    }

    private static Account toDomain(AccountEntity entity) {
        return new Account(
                Ulid.from(entity.getId()),
                entity.getClientId(),
                entity.getName(),
                entity.getType(),
                entity.getBalance()
        );
    }
}

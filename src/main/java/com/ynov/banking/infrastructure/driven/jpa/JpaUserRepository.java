package com.ynov.banking.infrastructure.driven.jpa;

import com.github.f4b6a3.ulid.Ulid;
import com.ynov.banking.domain.model.User;
import com.ynov.banking.domain.port.UserRepository;
import com.ynov.banking.infrastructure.driven.jpa.entity.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUserRepository implements UserRepository {

    private final JpaUserSpringRepository jpaUserSpringRepository;

    public JpaUserRepository(JpaUserSpringRepository jpaUserSpringRepository) {
        this.jpaUserSpringRepository = jpaUserSpringRepository;
    }

    @Override
    public void save(User user) {
        UserEntity entity = new UserEntity(
                user.id().toString(),
                user.login(),
                user.password(),
                user.clientId()
        );
        jpaUserSpringRepository.save(entity);
    }

    @Override
    public Optional<User> findByLogin(String login) {
        return jpaUserSpringRepository.findByLogin(login)
                .map(JpaUserRepository::toDomain);
    }

    @Override
    public boolean existsByLogin(String login) {
        return jpaUserSpringRepository.existsByLogin(login);
    }

    private static User toDomain(UserEntity entity) {
        return new User(
                Ulid.from(entity.getId()),
                entity.getLogin(),
                entity.getPassword(),
                entity.getClientId()
        );
    }
}

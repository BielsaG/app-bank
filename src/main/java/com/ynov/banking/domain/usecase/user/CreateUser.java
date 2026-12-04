package com.ynov.banking.domain.usecase.user;

import com.ynov.banking.domain.exception.UserAlreadyExistsException;
import com.ynov.banking.domain.model.User;
import com.ynov.banking.domain.port.UserRepository;

public class CreateUser {
    private final UserRepository userRepository;

    public CreateUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void create(String login, String password, String clientId) {
        if (userRepository.existsByLogin(login)) {
            throw new UserAlreadyExistsException(login);
        }
        userRepository.save(User.createUser(login, password, clientId));
    }
}

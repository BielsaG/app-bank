package com.ynov.banking.domain.usecase.user;

import com.ynov.banking.domain.exception.UserNotFoundException;
import com.ynov.banking.domain.model.User;
import com.ynov.banking.domain.port.UserRepository;

public class FindUser {
    private final UserRepository userRepository;

    public FindUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findByLogin(String login) {
        return userRepository.findByLogin(login)
                .orElseThrow(() -> new UserNotFoundException(login));
    }
}

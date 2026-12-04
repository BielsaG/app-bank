package com.ynov.banking.infrastructure.driving.rest;

import com.ynov.banking.domain.model.Client;
import com.ynov.banking.domain.model.User;
import com.ynov.banking.domain.usecase.client.CreateClient;
import com.ynov.banking.domain.usecase.user.CreateUser;
import com.ynov.banking.domain.usecase.user.FindUser;
import com.ynov.banking.infrastructure.driving.rest.dto.login.AuthResponse;
import com.ynov.banking.infrastructure.driving.rest.dto.login.LoginRequest;
import com.ynov.banking.infrastructure.driving.rest.dto.login.RegisterRequest;
import com.ynov.banking.infrastructure.driving.rest.security.JwtTokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final CreateClient createClient;

    private final CreateUser createUser;

    private final FindUser findUser;

    private final JwtTokenService jwtTokenService;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        Client client = createClient.create(request.firstName(), request.lastName());
        String clientId = client.id().toString();

        String hashedPassword = passwordEncoder.encode(request.password());
        createUser.create(request.login(), hashedPassword, clientId);

        String token = jwtTokenService.generate(request.login(), Map.of("clientId", clientId));
        return new AuthResponse(token, request.login(), clientId);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.login(), request.password())
        );

        User user = findUser.findByLogin(request.login());
        String token = jwtTokenService.generate(user.login(), Map.of("clientId", user.clientId()));
        return new AuthResponse(token, user.login(), user.clientId());
    }
}

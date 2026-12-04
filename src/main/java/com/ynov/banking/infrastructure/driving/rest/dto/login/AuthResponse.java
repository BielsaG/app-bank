package com.ynov.banking.infrastructure.driving.rest.dto.login;

public record AuthResponse(String token, String login, String clientId) {
}

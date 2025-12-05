package com.example.banking.infrastructure.driving.rest.dto;

public record AuthResponse(
        String token,
        String login,
        String clientId) {
}

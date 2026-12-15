package com.example.GestiondeProjetsAgile.dto.response;

public record AuthResponse(
        String token,
        String tokenType,
        long expiresInMs,
        UserResponse user
) {
}

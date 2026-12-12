package com.example.GestiondeProjetsAgile.dto.response;

import lombok.Builder;

@Builder
public record UserResponse(
        Long id,
        String nom,
        String prenom,
        String email
) {}
package com.example.GestiondeProjetsAgile.dto.request;

import jakarta.validation.constraints.NotBlank;

public record BacklogRequest(
        @NotBlank(message = "Le nom du backlog est obligatoire")
        String nom,
        String description
) {}
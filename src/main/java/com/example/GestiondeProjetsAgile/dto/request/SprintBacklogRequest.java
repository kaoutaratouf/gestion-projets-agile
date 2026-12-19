package com.example.GestiondeProjetsAgile.dto.request;


import jakarta.validation.constraints.NotBlank;

public record SprintBacklogRequest(
        @NotBlank String nom
) {}
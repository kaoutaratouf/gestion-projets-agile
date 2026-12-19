package com.example.GestiondeProjetsAgile.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record SprintRequest(
        @NotBlank String nom,
        String objectif,
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin
) {}
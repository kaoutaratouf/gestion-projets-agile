package com.example.GestiondeProjetsAgile.dto.response;

import com.example.GestiondeProjetsAgile.entity.enums.StatutSprint;

import java.time.LocalDate;

public record SprintResponse(
        Long id,
        String nom,
        String objectif,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutSprint statut,
        Long projetId,
        Long sprintBacklogId
) {}
package com.example.GestiondeProjetsAgile.dto.response;

import com.example.GestiondeProjetsAgile.entity.enums.ActionJournal;
import com.example.GestiondeProjetsAgile.entity.enums.StatutJournal;
import com.example.GestiondeProjetsAgile.entity.enums.TypeEntite;

import java.time.Instant;

public record JournalProjetResponse(
        Long id,
        String utilisateur,
        String role,
        ActionJournal action,
        TypeEntite entite,
        Long entiteId,
        Long projetId,
        StatutJournal statut,
        String details,
        String adresseIp,
        Instant dateAction
) {}

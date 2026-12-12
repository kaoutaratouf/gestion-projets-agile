package com.example.GestiondeProjetsAgile.dto.response;

import com.example.GestiondeProjetsAgile.entity.enums.RoleProjet;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record MembreProjetResponse(
        Long id,
        Long projetId,
        Long userId,
        String nom,
        String prenom,
        String email,
        RoleProjet role,
        LocalDate dateAjout
) {}
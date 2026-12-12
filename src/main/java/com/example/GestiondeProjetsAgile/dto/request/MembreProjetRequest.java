package com.example.GestiondeProjetsAgile.dto.request;

import com.example.GestiondeProjetsAgile.entity.enums.RoleProjet;
import jakarta.validation.constraints.NotNull;

public record MembreProjetRequest(

        @NotNull(message = "userId est obligatoire")
        Long userId,

        @NotNull(message = "Le rôle est obligatoire")
        RoleProjet role
) {}
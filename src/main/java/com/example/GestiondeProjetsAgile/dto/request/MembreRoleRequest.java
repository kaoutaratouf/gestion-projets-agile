package com.example.GestiondeProjetsAgile.dto.request;

import com.example.GestiondeProjetsAgile.entity.enums.RoleProjet;
import jakarta.validation.constraints.NotNull;

public record MembreRoleRequest(

        @NotNull(message = "Le rôle est obligatoire")
        RoleProjet role
) {}
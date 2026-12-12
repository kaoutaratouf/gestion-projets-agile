
package com.example.GestiondeProjetsAgile.dto.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record ProjectRequest(

        @NotBlank(message = "Le nom du projet est obligatoire")
        String nom,

        String description,

        LocalDate dateDebut,

        LocalDate dateFin

) {}


package com.example.GestiondeProjetsAgile.dto.response;

import lombok.Builder;
import java.time.LocalDate;

@Builder
public record ProjectResponse(
        Long id,
        String nom,
        String description,
        LocalDate dateDebut,
        LocalDate dateFin,
        Long productBacklogId
) {}

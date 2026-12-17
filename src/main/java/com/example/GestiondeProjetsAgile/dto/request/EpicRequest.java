package com.example.GestiondeProjetsAgile.dto.request;

import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EpicRequest {

    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 255, message = "Le titre ne doit pas dépasser 255 caractères")
    private String titre;

    private String description;

    // Optionnel : si null, la valeur par défaut TO_DO sera appliquée
    private Statut statut;

    private boolean parDefaut;

    @NotNull(message = "Le backlog est obligatoire")
    private Long backlogId;
}
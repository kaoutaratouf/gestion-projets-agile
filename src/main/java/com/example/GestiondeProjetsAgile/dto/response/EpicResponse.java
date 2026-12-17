package com.example.GestiondeProjetsAgile.dto.response;

import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EpicResponse {

    private Long id;
    private String titre;
    private String description;
    private Statut statut;
    private boolean parDefaut;
    private Long backlogId;
}
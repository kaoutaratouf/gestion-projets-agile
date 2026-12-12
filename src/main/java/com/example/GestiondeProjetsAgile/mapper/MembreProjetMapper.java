package com.example.GestiondeProjetsAgile.mapper;

import com.example.GestiondeProjetsAgile.dto.response.MembreProjetResponse;
import com.example.GestiondeProjetsAgile.entity.MembreProjet;
import org.springframework.stereotype.Component;

@Component
public class MembreProjetMapper {

    public MembreProjetResponse toResponse(MembreProjet membre) {
        return MembreProjetResponse.builder()
                .id(membre.getId())
                .projetId(membre.getProjet().getId())
                .userId(membre.getUser().getId())
                .nom(membre.getUser().getNom())
                .prenom(membre.getUser().getPrenom())
                .email(membre.getUser().getEmail())
                .role(membre.getRole())
                .dateAjout(membre.getDateAjout())
                .build();
    }
}
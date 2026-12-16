package com.example.GestiondeProjetsAgile.mapper;

import com.example.GestiondeProjetsAgile.dto.response.JournalProjetResponse;
import com.example.GestiondeProjetsAgile.entity.JournalProjet;
import org.springframework.stereotype.Component;

@Component
public class JournalProjetMapper {

    public JournalProjetResponse toResponse(JournalProjet j) {
        return new JournalProjetResponse(
                j.getId(),
                j.getUtilisateur(),
                j.getRole(),
                j.getAction(),
                j.getEntite(),
                j.getEntiteId(),
                j.getProjetId(),
                j.getStatut(),
                j.getDetails(),
                j.getAdresseIp(),
                j.getDateAction());
    }
}

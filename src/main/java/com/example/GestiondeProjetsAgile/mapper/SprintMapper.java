package com.example.GestiondeProjetsAgile.mapper;

import com.example.GestiondeProjetsAgile.dto.request.SprintRequest;
import com.example.GestiondeProjetsAgile.dto.response.SprintResponse;
import com.example.GestiondeProjetsAgile.entity.Sprint;
import org.springframework.stereotype.Component;

@Component
public class SprintMapper {

    public Sprint toEntity(SprintRequest request) {
        Sprint sprint = new Sprint();
        updateEntity(request, sprint);
        return sprint;
    }

    public void updateEntity(SprintRequest request, Sprint sprint) {
        sprint.setNom(request.nom());
        sprint.setObjectif(request.objectif());
        sprint.setDateDebut(request.dateDebut());
        sprint.setDateFin(request.dateFin());
    }

    public SprintResponse toResponse(Sprint sprint) {
        return new SprintResponse(
                sprint.getId(),
                sprint.getNom(),
                sprint.getObjectif(),
                sprint.getDateDebut(),
                sprint.getDateFin(),
                sprint.getStatut(),
                sprint.getProjet() != null ? sprint.getProjet().getId() : null,
                sprint.getSprintBacklog() != null ? sprint.getSprintBacklog().getId() : null
        );
    }
}
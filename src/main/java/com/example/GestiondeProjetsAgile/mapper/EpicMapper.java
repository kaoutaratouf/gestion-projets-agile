package com.example.GestiondeProjetsAgile.mapper;

import com.example.GestiondeProjetsAgile.dto.request.EpicRequest;
import com.example.GestiondeProjetsAgile.dto.response.EpicResponse;
import com.example.GestiondeProjetsAgile.entity.Epic;
import com.example.GestiondeProjetsAgile.entity.ProductBacklog;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import org.springframework.stereotype.Component;

@Component
public class EpicMapper {

    public Epic toEntity(EpicRequest request, ProductBacklog backlog) {
        return Epic.builder()
                .titre(request.getTitre())
                .description(request.getDescription())
                .statut(request.getStatut() != null ? request.getStatut() : Statut.TO_DO)
                .parDefaut(request.isParDefaut())
                .backlog(backlog)
                .build();
    }

    public void updateEntity(Epic epic, EpicRequest request, ProductBacklog backlog) {
        epic.setTitre(request.getTitre());
        epic.setDescription(request.getDescription());
        if (request.getStatut() != null) {
            epic.setStatut(request.getStatut());
        }
        epic.setParDefaut(request.isParDefaut());
        epic.setBacklog(backlog);
    }

    public EpicResponse toResponse(Epic epic) {
        return EpicResponse.builder()
                .id(epic.getId())
                .titre(epic.getTitre())
                .description(epic.getDescription())
                .statut(epic.getStatut())
                .parDefaut(epic.isParDefaut())
                .backlogId(epic.getBacklog().getId())
                .build();
    }
}
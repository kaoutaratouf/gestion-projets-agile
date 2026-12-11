package com.example.GestiondeProjetsAgile.mapper;

import com.example.GestiondeProjetsAgile.dto.request.BacklogRequest;
import com.example.GestiondeProjetsAgile.dto.response.BacklogResponse;
import com.example.GestiondeProjetsAgile.entity.ProductBacklog;
import org.springframework.stereotype.Component;

@Component
public class BacklogMapper {

    public BacklogResponse toResponse(ProductBacklog backlog) {
        return BacklogResponse.builder()
                .id(backlog.getId())
                .nom(backlog.getNom())
                .description(backlog.getDescription())
                .dateCreation(backlog.getDateCreation())
                .nombreEpics(backlog.getEpics().size())
                .build();
    }

    public ProductBacklog toEntity(BacklogRequest request) {
        return ProductBacklog.builder()
                .nom(request.nom())
                .description(request.description())
                .build();
    }

    public void updateEntity(ProductBacklog backlog, BacklogRequest request) {
        backlog.setNom(request.nom());
        backlog.setDescription(request.description());
    }
}
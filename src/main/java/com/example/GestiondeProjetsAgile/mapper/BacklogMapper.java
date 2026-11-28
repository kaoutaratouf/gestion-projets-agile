package com.example.GestiondeProjetsAgile.mapper;


import com.example.GestiondeProjetsAgile.dto.response.BacklogResponse;
import com.example.GestiondeProjetsAgile.entity.ProductBacklog;
import org.springframework.stereotype.Component;

@Component
public class BacklogMapper {

    public BacklogResponse toResponse(ProductBacklog backlog) {
        return new BacklogResponse(
                backlog.getId(),
                backlog.getNom(),
                backlog.getDescription(),
                backlog.getDateCreation(),
                backlog.getEpics().size()
        );
    }
}

package com.example.GestiondeProjetsAgile.dto.response;


import com.example.GestiondeProjetsAgile.entity.enums.Statut;

import java.util.List;

public record SprintBacklogResponse(
        Long id,
        String nom,
        Long sprintId,
        int pointsRestants,
        List<UserStoryResume> userStories
) {
    public record UserStoryResume(
            Long id,
            String titre,
            Statut statut,
            Integer storyPoints
    ) {}
}
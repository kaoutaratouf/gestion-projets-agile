package com.example.GestiondeProjetsAgile.mapper;

import com.example.GestiondeProjetsAgile.dto.response.SprintBacklogResponse;
import com.example.GestiondeProjetsAgile.dto.response.SprintBacklogResponse.UserStoryResume;
import com.example.GestiondeProjetsAgile.entity.SprintBacklog;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SprintBacklogMapper {

    public SprintBacklogResponse toResponse(SprintBacklog backlog) {
        List<UserStoryResume> stories = backlog.getUserStories().stream()
                .map(us -> new UserStoryResume(
                        us.getId(),
                        us.getTitre(),
                        us.getStatut(),
                        us.getStoryPoints()))
                .toList();

        return new SprintBacklogResponse(
                backlog.getId(),
                backlog.getNom(),
                backlog.getSprint().getId(),
                backlog.getPointsRestants(),
                stories
        );
    }
}
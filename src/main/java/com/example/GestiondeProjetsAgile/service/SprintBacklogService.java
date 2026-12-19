package com.example.GestiondeProjetsAgile.service;

import com.example.GestiondeProjetsAgile.dto.request.SprintBacklogRequest;
import com.example.GestiondeProjetsAgile.dto.response.SprintBacklogResponse;

public interface SprintBacklogService {

    SprintBacklogResponse trouverParSprint(Long sprintId);

    SprintBacklogResponse modifier(Long sprintId, SprintBacklogRequest request);

    SprintBacklogResponse ajouterUserStory(Long sprintId, Long userStoryId);

    SprintBacklogResponse retirerUserStory(Long sprintId, Long userStoryId);
}
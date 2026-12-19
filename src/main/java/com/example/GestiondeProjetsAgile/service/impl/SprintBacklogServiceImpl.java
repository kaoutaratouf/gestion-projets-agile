package com.example.GestiondeProjetsAgile.service.impl;

import com.example.GestiondeProjetsAgile.dto.request.SprintBacklogRequest;
import com.example.GestiondeProjetsAgile.dto.response.SprintBacklogResponse;
import com.example.GestiondeProjetsAgile.entity.SprintBacklog;
import com.example.GestiondeProjetsAgile.entity.UserStory;
import com.example.GestiondeProjetsAgile.entity.enums.StatutSprint;
import com.example.GestiondeProjetsAgile.mapper.SprintBacklogMapper;
import com.example.GestiondeProjetsAgile.repository.SprintBacklogRepository;
import com.example.GestiondeProjetsAgile.repository.UserStoryRepository;
import com.example.GestiondeProjetsAgile.service.SprintBacklogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Transactional
public class SprintBacklogServiceImpl implements SprintBacklogService {

    private final SprintBacklogRepository sprintBacklogRepository;
    private final UserStoryRepository userStoryRepository;
    private final SprintBacklogMapper sprintBacklogMapper;

    @Override
    @Transactional(readOnly = true)
    public SprintBacklogResponse trouverParSprint(Long sprintId) {
        return sprintBacklogMapper.toResponse(chargerBacklog(sprintId));
    }

    @Override
    public SprintBacklogResponse modifier(Long sprintId, SprintBacklogRequest request) {
        SprintBacklog backlog = chargerBacklog(sprintId);
        backlog.setNom(request.nom());
        return sprintBacklogMapper.toResponse(backlog);
    }

    @Override
    public SprintBacklogResponse ajouterUserStory(Long sprintId, Long userStoryId) {
        SprintBacklog backlog = chargerBacklog(sprintId);
        verifierSprintModifiable(backlog);

        UserStory us = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "UserStory introuvable : " + userStoryId));

        SprintBacklog actuel = us.getSprintBacklog();
        if (actuel != null) {
            if (actuel.getId().equals(backlog.getId())) {
                return sprintBacklogMapper.toResponse(backlog); // déjà dedans
            }
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Cette UserStory est déjà dans le backlog d'un autre sprint");
        }

        backlog.addUserStory(us);
        return sprintBacklogMapper.toResponse(backlog);
    }

    @Override
    public SprintBacklogResponse retirerUserStory(Long sprintId, Long userStoryId) {
        SprintBacklog backlog = chargerBacklog(sprintId);
        verifierSprintModifiable(backlog);

        UserStory us = backlog.getUserStories().stream()
                .filter(u -> u.getId().equals(userStoryId))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Cette UserStory n'est pas dans le backlog du sprint"));

        backlog.removeUserStory(us);
        return sprintBacklogMapper.toResponse(backlog);
    }

    // ---------- utilitaires ----------

    private SprintBacklog chargerBacklog(Long sprintId) {
        return sprintBacklogRepository.findBySprintId(sprintId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Backlog introuvable pour le sprint : " + sprintId));
    }

    private void verifierSprintModifiable(SprintBacklog backlog) {
        if (backlog.getSprint().getStatut() == StatutSprint.TERMINE) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Le backlog d'un sprint terminé ne peut plus être modifié");
        }
    }
}
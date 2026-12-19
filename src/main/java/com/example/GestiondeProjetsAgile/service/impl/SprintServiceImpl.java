package com.example.GestiondeProjetsAgile.service.impl;

import com.example.GestiondeProjetsAgile.dto.request.SprintRequest;
import com.example.GestiondeProjetsAgile.dto.response.SprintResponse;
import com.example.GestiondeProjetsAgile.entity.Project;
import com.example.GestiondeProjetsAgile.entity.Sprint;
import com.example.GestiondeProjetsAgile.entity.SprintBacklog;
import com.example.GestiondeProjetsAgile.entity.UserStory;
import com.example.GestiondeProjetsAgile.entity.enums.StatutSprint;
import com.example.GestiondeProjetsAgile.mapper.SprintMapper;
import com.example.GestiondeProjetsAgile.repository.ProjectRepository;
import com.example.GestiondeProjetsAgile.repository.SprintRepository;
import com.example.GestiondeProjetsAgile.service.SprintService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SprintServiceImpl implements SprintService {

    private final SprintRepository sprintRepository;
    private final ProjectRepository projectRepository;
    private final SprintMapper sprintMapper;

    @Override
    public SprintResponse creer(Long projetId, SprintRequest request) {
        validerDates(request);

        Project projet = projectRepository.findById(projetId)
                .orElseThrow(() -> introuvable("Projet", projetId));

        Sprint sprint = sprintMapper.toEntity(request);
        projet.addSprint(sprint);

        // Relation 1-1 obligatoire : le backlog est créé avec le sprint
        SprintBacklog backlog = new SprintBacklog();
        backlog.setNom("Backlog - " + sprint.getNom());
        sprint.setSprintBacklog(backlog);

        return sprintMapper.toResponse(sprintRepository.save(sprint));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SprintResponse> listerParProjet(Long projetId) {
        if (!projectRepository.existsById(projetId)) {
            throw introuvable("Projet", projetId);
        }
        return sprintRepository.findByProjetIdOrderByDateDebutAsc(projetId).stream()
                .map(sprintMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SprintResponse trouver(Long id) {
        return sprintMapper.toResponse(chargerSprint(id));
    }

    @Override
    public SprintResponse modifier(Long id, SprintRequest request) {
        validerDates(request);
        Sprint sprint = chargerSprint(id);

        if (sprint.getStatut() == StatutSprint.TERMINE) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Un sprint terminé ne peut plus être modifié");
        }

        sprintMapper.updateEntity(request, sprint);
        return sprintMapper.toResponse(sprint);
    }

    @Override
    public SprintResponse demarrer(Long id) {
        Sprint sprint = chargerSprint(id);

        if (sprint.getStatut() != StatutSprint.PLANIFIE) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Seul un sprint PLANIFIE peut être démarré");
        }
        if (sprintRepository.existsByProjetIdAndStatut(
                sprint.getProjet().getId(), StatutSprint.EN_COURS)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Un autre sprint est déjà en cours pour ce projet");
        }

        sprint.setStatut(StatutSprint.EN_COURS);
        return sprintMapper.toResponse(sprint);
    }

    @Override
    public SprintResponse terminer(Long id) {
        Sprint sprint = chargerSprint(id);

        if (sprint.getStatut() != StatutSprint.EN_COURS) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Seul un sprint EN_COURS peut être terminé");
        }

        sprint.setStatut(StatutSprint.TERMINE);
        return sprintMapper.toResponse(sprint);
    }

    @Override
    public void supprimer(Long id) {
        Sprint sprint = chargerSprint(id);

        // Les UserStory existent indépendamment du sprint : on les libère
        // avant la suppression pour ne pas violer la clé étrangère
        if (sprint.getSprintBacklog() != null) {
            for (UserStory us : sprint.getSprintBacklog().getUserStories()) {
                us.setSprintBacklog(null);
            }
        }
        sprintRepository.delete(sprint);
    }

    // ---------- utilitaires ----------

    private Sprint chargerSprint(Long id) {
        return sprintRepository.findById(id)
                .orElseThrow(() -> introuvable("Sprint", id));
    }

    private void validerDates(SprintRequest request) {
        if (request.dateFin().isBefore(request.dateDebut())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La date de fin doit être postérieure à la date de début");
        }
    }

    private ResponseStatusException introuvable(String type, Long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, type + " introuvable : " + id);
    }
}
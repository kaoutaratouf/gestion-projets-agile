
package com.example.GestiondeProjetsAgile.service.impl;

import com.example.GestiondeProjetsAgile.annotation.Journalise;
import com.example.GestiondeProjetsAgile.dto.request.ProjectRequest;
import com.example.GestiondeProjetsAgile.dto.response.ProjectResponse;
import com.example.GestiondeProjetsAgile.entity.Project;
import com.example.GestiondeProjetsAgile.entity.enums.ActionJournal;
import com.example.GestiondeProjetsAgile.entity.enums.TypeEntite;
import com.example.GestiondeProjetsAgile.mapper.ProjectMapper;
import com.example.GestiondeProjetsAgile.repository.ProjectRepository;
import com.example.GestiondeProjetsAgile.service.ProjectService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.GestiondeProjetsAgile.exception.ResourceNotFoundException;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;

    public ProjectServiceImpl(ProjectRepository projectRepository,
                              ProjectMapper projectMapper) {
        this.projectRepository = projectRepository;
        this.projectMapper = projectMapper;
    }

    // GET ALL
    @Override
    public List<ProjectResponse> findAll() {
        return projectRepository.findAll().stream()
                .map(projectMapper::toResponse)
                .toList();
    }

    // GET BY ID
    @Override
    public ProjectResponse findById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        return projectMapper.toResponse(project);
    }

    // CREATE
    @Override
    @Transactional
    @Journalise(
            action = ActionJournal.CREATION,
            entite = TypeEntite.PROJET,
            projetId = "#result.id()",
            entiteId = "#result.id()",
            details = "'Project created'"
    )
    public ProjectResponse create(ProjectRequest request) {
        Project project = projectMapper.toEntity(request);

        Project savedProject = projectRepository.save(project);

        return projectMapper.toResponse(savedProject);
    }

    // UPDATE
    @Override
    @Transactional
    @Journalise(action = ActionJournal.MODIFICATION, entite = TypeEntite.PROJET,
            projetId = "#id", entiteId = "#id",
            details = "'Project updated'")
    public ProjectResponse update(Long id, ProjectRequest request) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        projectMapper.updateEntity(project, request);

        Project updatedProject = projectRepository.save(project);

        return projectMapper.toResponse(updatedProject);
    }

    // DELETE
    @Override
    @Transactional
    @Journalise(action = ActionJournal.SUPPRESSION, entite = TypeEntite.PROJET,
            projetId = "#id", entiteId = "#id",
            details = "'Project deleted'")
    public void delete(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Project not found");
        }

        projectRepository.deleteById(id);
    }
}

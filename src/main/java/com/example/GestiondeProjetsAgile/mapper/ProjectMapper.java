
package com.example.GestiondeProjetsAgile.mapper;

import com.example.GestiondeProjetsAgile.dto.request.ProjectRequest;
import com.example.GestiondeProjetsAgile.dto.response.ProjectResponse;
import com.example.GestiondeProjetsAgile.entity.Project;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {

    public ProjectResponse toResponse(Project project) {
        return ProjectResponse.builder()
                .id(project.getId())
                .nom(project.getNom())
                .description(project.getDescription())
                .dateDebut(project.getDateDebut())
                .dateFin(project.getDateFin())
                .productBacklogId(
                        project.getProductBacklog() != null
                                ? project.getProductBacklog().getId()
                                : null)
                .build();
    }

    public Project toEntity(ProjectRequest request) {
        return Project.builder()
                .nom(request.nom())
                .description(request.description())
                .dateDebut(request.dateDebut())
                .dateFin(request.dateFin())
                .build();
    }

    public void updateEntity(Project project, ProjectRequest request) {
        project.setNom(request.nom());
        project.setDescription(request.description());
        project.setDateDebut(request.dateDebut());
        project.setDateFin(request.dateFin());
    }
}

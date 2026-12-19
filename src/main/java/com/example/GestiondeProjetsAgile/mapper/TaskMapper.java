package com.example.GestiondeProjetsAgile.mapper;




import com.example.GestiondeProjetsAgile.dto.request.TaskRequest;
import com.example.GestiondeProjetsAgile.dto.response.TaskResponse;
import com.example.GestiondeProjetsAgile.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public void updateEntity(Task t, TaskRequest r) {
        t.setTitre(r.titre());
        t.setDescription(r.description());
        t.setHeuresEstimees(r.heuresEstimees());
        if (r.heuresRestantes() != null) {
            t.setHeuresRestantes(r.heuresRestantes());
        }
    }

    public TaskResponse toResponse(Task t) {
        return new TaskResponse(t.getId(), t.getTitre(), t.getDescription(), t.getStatut(),
                t.getHeuresEstimees(), t.getHeuresRestantes(), t.getUserStory().getId(),
                t.getAssigne() == null ? null : t.getAssigne().getId(),
                t.getAssigne() == null ? null : t.getAssigne().getPrenom() + " " + t.getAssigne().getNom());
    }
}


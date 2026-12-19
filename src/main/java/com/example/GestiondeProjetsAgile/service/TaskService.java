package com.example.GestiondeProjetsAgile.service;




import com.example.GestiondeProjetsAgile.dto.request.TaskRequest;
import com.example.GestiondeProjetsAgile.dto.response.TaskResponse;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import java.util.List;

public interface TaskService {
    TaskResponse create(Long backlogId, Long userStoryId, TaskRequest request);
    List<TaskResponse> findAll(Long backlogId, Long userStoryId, Statut statut, Long assigneId);
    TaskResponse findById(Long backlogId, Long userStoryId, Long id);
    TaskResponse update(Long backlogId, Long userStoryId, Long id, TaskRequest request);
    TaskResponse changeStatut(Long backlogId, Long userStoryId, Long id, Statut statut);
    TaskResponse assigner(Long backlogId, Long userStoryId, Long id, Long assigneId);
    void delete(Long backlogId, Long userStoryId, Long id);
}

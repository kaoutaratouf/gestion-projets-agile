package com.example.GestiondeProjetsAgile.service.impl;




import com.example.GestiondeProjetsAgile.dto.request.TaskRequest;
import com.example.GestiondeProjetsAgile.dto.response.TaskResponse;
import com.example.GestiondeProjetsAgile.entity.*;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import com.example.GestiondeProjetsAgile.exception.ResourceNotFoundException;
import com.example.GestiondeProjetsAgile.mapper.TaskMapper;
import com.example.GestiondeProjetsAgile.repository.*;
import com.example.GestiondeProjetsAgile.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;
    private final UserRepository userRepository;
    private final TaskMapper mapper;

    @Override
    public TaskResponse create(Long backlogId, Long userStoryId, TaskRequest request) {
        Task task = new Task();
        mapper.updateEntity(task, request);
        if (task.getHeuresRestantes() == null) {
            task.setHeuresRestantes(task.getHeuresEstimees());
        }
        task.setUserStory(findUserStory(backlogId, userStoryId));
        task.setAssigne(findUser(request.assigneId()));
        return mapper.toResponse(taskRepository.save(task));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> findAll(Long backlogId, Long userStoryId, Statut statut, Long assigneId) {
        findUserStory(backlogId, userStoryId);
        return taskRepository.search(userStoryId, statut, assigneId)
                .stream().map(mapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponse findById(Long backlogId, Long userStoryId, Long id) {
        return mapper.toResponse(findTask(backlogId, userStoryId, id));
    }

    @Override
    public TaskResponse update(Long backlogId, Long userStoryId, Long id, TaskRequest request) {
        Task task = findTask(backlogId, userStoryId, id);
        mapper.updateEntity(task, request);
        task.setAssigne(findUser(request.assigneId()));
        return mapper.toResponse(task);
    }

    @Override
    public TaskResponse changeStatut(Long backlogId, Long userStoryId, Long id, Statut statut) {
        Task task = findTask(backlogId, userStoryId, id);
        task.setStatut(statut);
        if (statut == Statut.DONE) {
            task.setHeuresRestantes(0);
        }
        return mapper.toResponse(task);
    }

    @Override
    public TaskResponse assigner(Long backlogId, Long userStoryId, Long id, Long assigneId) {
        Task task = findTask(backlogId, userStoryId, id);
        task.setAssigne(findUser(assigneId));
        return mapper.toResponse(task);
    }

    @Override
    public void delete(Long backlogId, Long userStoryId, Long id) {
        taskRepository.delete(findTask(backlogId, userStoryId, id));
    }

    private UserStory findUserStory(Long backlogId, Long userStoryId) {
        return userStoryRepository.findByIdAndEpicBacklogId(userStoryId, backlogId)
                .orElseThrow(() -> new ResourceNotFoundException("User Story introuvable : " + userStoryId));
    }

    private Task findTask(Long backlogId, Long userStoryId, Long id) {
        findUserStory(backlogId, userStoryId);
        return taskRepository.findByIdAndUserStoryId(id, userStoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Task introuvable : " + id));
    }

    private User findUser(Long userId) {
        if (userId == null) return null;
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable : " + userId));
    }
}


package com.example.GestiondeProjetsAgile.service.impl;



import com.example.GestiondeProjetsAgile.dto.request.UserStoryRequest;
import com.example.GestiondeProjetsAgile.dto.response.UserStoryResponse;
import com.example.GestiondeProjetsAgile.entity.enums.Priorite;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;

import com.example.GestiondeProjetsAgile.entity.*;
import com.example.GestiondeProjetsAgile.exception.ResourceNotFoundException;
import com.example.GestiondeProjetsAgile.mapper.UserStoryMapper;
import com.example.GestiondeProjetsAgile.repository.*;
import com.example.GestiondeProjetsAgile.service.UserStoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional
public class UserStoryServiceImpl implements UserStoryService {

    private final UserStoryRepository userStoryRepository;
    private final EpicRepository epicRepository;
    private final UserStoryMapper mapper;

    @Override
    public UserStoryResponse create(Long backlogId, UserStoryRequest request) {
        UserStory story = new UserStory();
        mapper.updateEntity(story, request);
        story.setEpic(findEpic(backlogId, request.epicId()));
        story.setRang(userStoryRepository.findMaxRang(backlogId) + 1);
        return mapper.toResponse(userStoryRepository.save(story));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserStoryResponse> findAll(Long backlogId, Statut statut, Priorite priorite, Long epicId) {
        return userStoryRepository.search(backlogId, statut, priorite, epicId)
                .stream().map(mapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UserStoryResponse findById(Long backlogId, Long id) {
        return mapper.toResponse(findStory(backlogId, id));
    }

    @Override
    public UserStoryResponse update(Long backlogId, Long id, UserStoryRequest request) {
        UserStory story = findStory(backlogId, id);
        mapper.updateEntity(story, request);
        story.setEpic(findEpic(backlogId, request.epicId()));
        return mapper.toResponse(story);
    }

    @Override
    public UserStoryResponse changeStatut(Long backlogId, Long id, Statut statut) {
        UserStory story = findStory(backlogId, id);
        if (story.getStatut() != statut) {
            story.setStatut(statut);
            story.setDateTerminaison(statut == Statut.DONE ? LocalDate.now() : null);
        }
        return mapper.toResponse(story);
    }

    @Override
    public UserStoryResponse changeRang(Long backlogId, Long id, int rang) {
        UserStory story = findStory(backlogId, id);
        List<UserStory> stories = new ArrayList<>(userStoryRepository.search(backlogId, null, null, null));
        stories.remove(story);
        stories.add(Math.min(rang - 1, stories.size()), story);
        for (int i = 0; i < stories.size(); i++) {
            stories.get(i).setRang(i + 1);
        }
        return mapper.toResponse(story);
    }

    @Override
    public void delete(Long backlogId, Long id) {
        userStoryRepository.delete(findStory(backlogId, id));
    }

    private UserStory findStory(Long backlogId, Long id) {
        return userStoryRepository.findByIdAndEpicBacklogId(id, backlogId)
                .orElseThrow(() -> new ResourceNotFoundException("User Story introuvable : " + id));
    }

    private Epic findEpic(Long backlogId, Long epicId) {
        Optional<Epic> epic = epicId == null
                ? epicRepository.findByBacklogIdAndParDefautTrue(backlogId)
                : epicRepository.findByIdAndBacklogId(epicId, backlogId);
        return epic.orElseThrow(() -> new ResourceNotFoundException("Epic introuvable dans ce backlog"));
    }
}


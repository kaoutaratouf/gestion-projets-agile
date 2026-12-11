package com.example.GestiondeProjetsAgile.service.impl;

import com.example.GestiondeProjetsAgile.dto.request.BacklogRequest;
import com.example.GestiondeProjetsAgile.dto.response.BacklogResponse;
import com.example.GestiondeProjetsAgile.entity.Epic;
import com.example.GestiondeProjetsAgile.entity.ProductBacklog;
import com.example.GestiondeProjetsAgile.exception.ResourceNotFoundException;
import com.example.GestiondeProjetsAgile.mapper.BacklogMapper;
import com.example.GestiondeProjetsAgile.repository.ProductBacklogRepository;
import com.example.GestiondeProjetsAgile.service.ProductBacklogService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductBacklogServiceImpl implements ProductBacklogService {

    private final ProductBacklogRepository backlogRepository;
    private final BacklogMapper backlogMapper;

    public ProductBacklogServiceImpl(ProductBacklogRepository backlogRepository,
                                     BacklogMapper backlogMapper) {
        this.backlogRepository = backlogRepository;
        this.backlogMapper = backlogMapper;
    }

    @Override
    public List<BacklogResponse> findAll() {
        return backlogRepository.findAll().stream()
                .map(backlogMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public BacklogResponse create(BacklogRequest request) {

        // 1. DTO -> entité
        ProductBacklog backlog = backlogMapper.toEntity(request);

        // 2. Règle métier : chaque backlog a un Epic par défaut
        Epic defaultEpic = Epic.builder()
                .titre("Sans Epic")
                .description("Epic par défaut")
                .parDefaut(true)
                .backlog(backlog)
                .build();

        // 3. Ajouter l'Epic dans la liste du backlog (pour que le cascade l'enregistre)
        backlog.getEpics().add(defaultEpic);

        // 4. Enregistrer le backlog (et son Epic avec lui)
        ProductBacklog saved = backlogRepository.save(backlog);

        // 5. Entité -> DTO
        return backlogMapper.toResponse(saved);
    }

    @Override
    public BacklogResponse findById(Long id) {
        ProductBacklog backlog = getBacklogOrThrow(id);
        return backlogMapper.toResponse(backlog);
    }

    @Override
    @Transactional
    public BacklogResponse update(Long id, BacklogRequest request) {
        ProductBacklog backlog = getBacklogOrThrow(id);
        backlogMapper.updateEntity(backlog, request);
        return backlogMapper.toResponse(backlog);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        ProductBacklog backlog = getBacklogOrThrow(id);
        backlogRepository.delete(backlog);
    }

    // Méthode privée pour éviter de répéter le orElseThrow trois fois
    private ProductBacklog getBacklogOrThrow(Long id) {
        return backlogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Backlog introuvable avec l'id " + id));
    }
}
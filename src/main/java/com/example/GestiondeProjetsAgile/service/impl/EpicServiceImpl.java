package com.example.GestiondeProjetsAgile.service.impl;

import com.example.GestiondeProjetsAgile.dto.request.EpicRequest;
import com.example.GestiondeProjetsAgile.dto.response.EpicResponse;
import com.example.GestiondeProjetsAgile.entity.Epic;
import com.example.GestiondeProjetsAgile.entity.ProductBacklog;
import com.example.GestiondeProjetsAgile.mapper.EpicMapper;
import com.example.GestiondeProjetsAgile.repository.EpicRepository;
import com.example.GestiondeProjetsAgile.repository.ProductBacklogRepository;
import com.example.GestiondeProjetsAgile.service.EpicService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EpicServiceImpl implements EpicService {

    private final EpicRepository epicRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final EpicMapper epicMapper;

    @Override
    public EpicResponse creer(EpicRequest request) {
        ProductBacklog backlog = trouverBacklog(request.getBacklogId());
        if (request.isParDefaut()
                && epicRepository.findByBacklogIdAndParDefautTrue(backlog.getId()).isPresent()) {
            throw new IllegalStateException("Ce backlog a déjà un epic par défaut");
        }
        Epic epic = epicMapper.toEntity(request, backlog);
        return epicMapper.toResponse(epicRepository.save(epic));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EpicResponse> listerParBacklog(Long backlogId) {
        return epicRepository.findByBacklogId(backlogId).stream()
                .map(epicMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EpicResponse trouverParId(Long id) {
        return epicMapper.toResponse(trouverEpic(id));
    }

    @Override
    public EpicResponse modifier(Long id, EpicRequest request) {
        Epic epic = trouverEpic(id);
        ProductBacklog backlog = trouverBacklog(request.getBacklogId());
        if (request.isParDefaut()) {
            epicRepository.findByBacklogIdAndParDefautTrue(backlog.getId())
                    .filter(autre -> !autre.getId().equals(id))
                    .ifPresent(autre -> {
                        throw new IllegalStateException("Ce backlog a déjà un epic par défaut");
                    });
        }
        epicMapper.updateEntity(epic, request, backlog);
        return epicMapper.toResponse(epic);
    }

    @Override
    public void supprimer(Long id) {
        Epic epic = trouverEpic(id);
        if (epic.isParDefaut()) {
            throw new IllegalStateException("L'epic par défaut ne peut pas être supprimé");
        }
        epicRepository.delete(epic);
    }

    private Epic trouverEpic(Long id) {
        return epicRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Epic introuvable : " + id));
    }

    private ProductBacklog trouverBacklog(Long id) {
        return productBacklogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Backlog introuvable : " + id));
    }
}
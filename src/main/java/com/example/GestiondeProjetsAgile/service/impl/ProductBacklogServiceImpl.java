package com.example.GestiondeProjetsAgile.service.impl;

import com.example.GestiondeProjetsAgile.dto.response.BacklogResponse;
import com.example.GestiondeProjetsAgile.mapper.BacklogMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.GestiondeProjetsAgile.repository.ProductBacklogRepository;
import com.example.GestiondeProjetsAgile.service.ProductBacklogService;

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
}
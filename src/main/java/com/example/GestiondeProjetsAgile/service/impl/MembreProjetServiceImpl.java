package com.example.GestiondeProjetsAgile.service.impl;

import com.example.GestiondeProjetsAgile.dto.request.MembreProjetRequest;
import com.example.GestiondeProjetsAgile.dto.request.MembreRoleRequest;
import com.example.GestiondeProjetsAgile.dto.response.MembreProjetResponse;
import com.example.GestiondeProjetsAgile.entity.MembreProjet;
import com.example.GestiondeProjetsAgile.entity.Project;
import com.example.GestiondeProjetsAgile.entity.User;
import com.example.GestiondeProjetsAgile.exception.DuplicateResourceException;
import com.example.GestiondeProjetsAgile.exception.ResourceNotFoundException;
import com.example.GestiondeProjetsAgile.mapper.MembreProjetMapper;
import com.example.GestiondeProjetsAgile.repository.MembreProjetRepository;
import com.example.GestiondeProjetsAgile.repository.ProjectRepository;
import com.example.GestiondeProjetsAgile.repository.UserRepository;
import com.example.GestiondeProjetsAgile.service.MembreProjetService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class MembreProjetServiceImpl implements MembreProjetService {

    private final MembreProjetRepository membreRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final MembreProjetMapper membreMapper;

    public MembreProjetServiceImpl(MembreProjetRepository membreRepository,
                                   ProjectRepository projectRepository,
                                   UserRepository userRepository,
                                   MembreProjetMapper membreMapper) {
        this.membreRepository = membreRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
        this.membreMapper = membreMapper;
    }

    @Override
    public List<MembreProjetResponse> findByProjet(Long projetId) {
        if (!projectRepository.existsById(projetId)) {
            throw new ResourceNotFoundException("Project not found");
        }
        return membreRepository.findByProjetId(projetId).stream()
                .map(membreMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public MembreProjetResponse addMembre(Long projetId, MembreProjetRequest request) {
        Project projet = projectRepository.findById(projetId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (membreRepository.existsByProjetIdAndUserId(projetId, request.userId())) {
            throw new DuplicateResourceException("User is already a member of this project");
        }

        MembreProjet membre = MembreProjet.builder()
                .projet(projet)
                .user(user)
                .role(request.role())
                .build();

        return membreMapper.toResponse(membreRepository.save(membre));
    }

    @Override
    @Transactional
    public MembreProjetResponse updateRole(Long projetId, Long membreId, MembreRoleRequest request) {
        MembreProjet membre = membreRepository.findByIdAndProjetId(membreId, projetId)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found in this project"));

        membre.setRole(request.role());
        return membreMapper.toResponse(membreRepository.save(membre));
    }

    @Override
    @Transactional
    public void removeMembre(Long projetId, Long membreId) {
        MembreProjet membre = membreRepository.findByIdAndProjetId(membreId, projetId)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found in this project"));

        membreRepository.delete(membre);
    }
}
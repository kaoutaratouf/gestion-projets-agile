package com.example.GestiondeProjetsAgile.service;

import com.example.GestiondeProjetsAgile.dto.request.MembreProjetRequest;
import com.example.GestiondeProjetsAgile.dto.request.MembreRoleRequest;
import com.example.GestiondeProjetsAgile.dto.response.MembreProjetResponse;

import java.util.List;

public interface MembreProjetService {

    List<MembreProjetResponse> findByProjet(Long projetId);

    MembreProjetResponse addMembre(Long projetId, MembreProjetRequest request);

    MembreProjetResponse updateRole(Long projetId, Long membreId, MembreRoleRequest request);

    void removeMembre(Long projetId, Long membreId);
}
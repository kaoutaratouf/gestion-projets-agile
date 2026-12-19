package com.example.GestiondeProjetsAgile.service;


import com.example.GestiondeProjetsAgile.dto.response.ProjectResponse;
import com.example.GestiondeProjetsAgile.dto.request.SprintRequest;
import com.example.GestiondeProjetsAgile.dto.response.SprintResponse;

import java.util.List;

public interface SprintService {

    SprintResponse creer(Long projetId, SprintRequest request);

    List<SprintResponse> listerParProjet(Long projetId);

    SprintResponse trouver(Long id);

    SprintResponse modifier(Long id, SprintRequest request);

    SprintResponse demarrer(Long id);

    SprintResponse terminer(Long id);

    void supprimer(Long id);
}
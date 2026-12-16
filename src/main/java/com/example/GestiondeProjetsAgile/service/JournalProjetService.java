package com.example.GestiondeProjetsAgile.service;

import com.example.GestiondeProjetsAgile.dto.response.JournalProjetResponse;
import com.example.GestiondeProjetsAgile.entity.enums.ActionJournal;
import com.example.GestiondeProjetsAgile.entity.enums.StatutJournal;
import com.example.GestiondeProjetsAgile.entity.enums.TypeEntite;

import java.util.List;

public interface JournalProjetService {

    void enregistrer(ActionJournal action, TypeEntite entite, Long projetId,
                     Long entiteId, StatutJournal statut, String details);

    List<JournalProjetResponse> findByProjet(Long projetId, int page, int size);
}

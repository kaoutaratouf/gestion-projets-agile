package com.example.GestiondeProjetsAgile.controller;

import com.example.GestiondeProjetsAgile.dto.request.SprintRequest;
import com.example.GestiondeProjetsAgile.dto.response.SprintResponse;
import com.example.GestiondeProjetsAgile.service.SprintService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SprintController {

    private final SprintService sprintService;

    @PostMapping("/projets/{projetId}/sprints")
    public ResponseEntity<SprintResponse> creer(@PathVariable Long projetId,
                                                @Valid @RequestBody SprintRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(sprintService.creer(projetId, request));
    }

    @GetMapping("/projets/{projetId}/sprints")
    public List<SprintResponse> listerParProjet(@PathVariable Long projetId) {
        return sprintService.listerParProjet(projetId);
    }

    @GetMapping("/sprints/{id}")
    public SprintResponse trouver(@PathVariable Long id) {
        return sprintService.trouver(id);
    }

    @PutMapping("/sprints/{id}")
    public SprintResponse modifier(@PathVariable Long id,
                                   @Valid @RequestBody SprintRequest request) {
        return sprintService.modifier(id, request);
    }

    @PatchMapping("/sprints/{id}/demarrer")
    public SprintResponse demarrer(@PathVariable Long id) {
        return sprintService.demarrer(id);
    }

    @PatchMapping("/sprints/{id}/terminer")
    public SprintResponse terminer(@PathVariable Long id) {
        return sprintService.terminer(id);
    }

    @DeleteMapping("/sprints/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        sprintService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
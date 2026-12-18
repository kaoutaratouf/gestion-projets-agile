
package com.example.GestiondeProjetsAgile.controller;

import com.example.GestiondeProjetsAgile.dto.request.MembreProjetRequest;
import com.example.GestiondeProjetsAgile.dto.request.MembreRoleRequest;
import com.example.GestiondeProjetsAgile.dto.response.MembreProjetResponse;
import com.example.GestiondeProjetsAgile.service.MembreProjetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectId}/members")
public class MembreProjetController {

    private final MembreProjetService membreService;

    public MembreProjetController(MembreProjetService membreService) {
        this.membreService = membreService;
    }

    // Tous les membres du projet peuvent consulter
    @GetMapping
    @PreAuthorize("hasAuthority('PROJECT_' + #projectId + '_MEMBER_READ')")
    public ResponseEntity<List<MembreProjetResponse>> getMembers(
            @PathVariable Long projectId) {

        return ResponseEntity.ok(membreService.findByProjet(projectId));
    }

    // Seul le Scrum Master peut ajouter
    @PostMapping
    @PreAuthorize("hasAuthority('PROJECT_' + #projectId + '_MEMBER_ADD')")
    public ResponseEntity<MembreProjetResponse> addMember(
            @PathVariable Long projectId,
            @Valid @RequestBody MembreProjetRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(membreService.addMembre(projectId, request));
    }

    // Seul le Scrum Master peut modifier le rôle
    @PutMapping("/{membreId}")
    @PreAuthorize("hasAuthority('PROJECT_' + #projectId + '_MEMBER_ROLE_UPDATE')")
    public ResponseEntity<MembreProjetResponse> updateRole(
            @PathVariable Long projectId,
            @PathVariable Long membreId,
            @Valid @RequestBody MembreRoleRequest request) {

        return ResponseEntity.ok(
                membreService.updateRole(projectId, membreId, request));
    }

    // Seul le Scrum Master peut supprimer
    @DeleteMapping("/{membreId}")
    @PreAuthorize("hasAuthority('PROJECT_' + #projectId + '_MEMBER_DELETE')")
    public ResponseEntity<Void> removeMember(
            @PathVariable Long projectId,
            @PathVariable Long membreId) {

        membreService.removeMembre(projectId, membreId);
        return ResponseEntity.noContent().build();
    }
}

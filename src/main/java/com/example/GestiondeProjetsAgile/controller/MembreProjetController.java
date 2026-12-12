package com.example.GestiondeProjetsAgile.controller;

import com.example.GestiondeProjetsAgile.dto.request.MembreProjetRequest;
import com.example.GestiondeProjetsAgile.dto.request.MembreRoleRequest;
import com.example.GestiondeProjetsAgile.dto.response.MembreProjetResponse;
import com.example.GestiondeProjetsAgile.service.MembreProjetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectId}/members")
public class MembreProjetController {

    private final MembreProjetService membreService;

    public MembreProjetController(MembreProjetService membreService) {
        this.membreService = membreService;
    }

    // GET /api/projects/{projectId}/members
    @GetMapping
    public ResponseEntity<List<MembreProjetResponse>> getMembers(@PathVariable Long projectId) {
        return ResponseEntity.ok(membreService.findByProjet(projectId));
    }

    // POST /api/projects/{projectId}/members
    @PostMapping
    public ResponseEntity<MembreProjetResponse> addMember(
            @PathVariable Long projectId,
            @Valid @RequestBody MembreProjetRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(membreService.addMembre(projectId, request));
    }

    // PUT /api/projects/{projectId}/members/{membreId}
    @PutMapping("/{membreId}")
    public ResponseEntity<MembreProjetResponse> updateRole(
            @PathVariable Long projectId,
            @PathVariable Long membreId,
            @Valid @RequestBody MembreRoleRequest request) {
        return ResponseEntity.ok(membreService.updateRole(projectId, membreId, request));
    }

    // DELETE /api/projects/{projectId}/members/{membreId}
    @DeleteMapping("/{membreId}")
    public ResponseEntity<Void> removeMember(@PathVariable Long projectId,
                                             @PathVariable Long membreId) {
        membreService.removeMembre(projectId, membreId);
        return ResponseEntity.noContent().build();
    }
}
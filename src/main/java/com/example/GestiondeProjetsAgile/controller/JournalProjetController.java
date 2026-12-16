package com.example.GestiondeProjetsAgile.controller;

import com.example.GestiondeProjetsAgile.dto.response.JournalProjetResponse;
import com.example.GestiondeProjetsAgile.service.JournalProjetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectId}/journal")
public class JournalProjetController {

    private final JournalProjetService journalService;

    public JournalProjetController(JournalProjetService journalService) {
        this.journalService = journalService;
    }

    // GET /api/projects/{projectId}/journal?page=0&size=20  (newest first)
    @GetMapping
    public ResponseEntity<List<JournalProjetResponse>> getJournal(
            @PathVariable Long projectId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(journalService.findByProjet(projectId, page, size));
    }
}

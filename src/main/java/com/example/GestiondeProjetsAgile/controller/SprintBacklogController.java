package com.example.GestiondeProjetsAgile.controller;

import com.example.GestiondeProjetsAgile.dto.request.SprintBacklogRequest;
import com.example.GestiondeProjetsAgile.dto.response.SprintBacklogResponse;
import com.example.GestiondeProjetsAgile.service.SprintBacklogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sprints/{sprintId}/backlog")
@RequiredArgsConstructor
public class SprintBacklogController {

    private final SprintBacklogService sprintBacklogService;

    @GetMapping
    public SprintBacklogResponse trouver(@PathVariable Long sprintId) {
        return sprintBacklogService.trouverParSprint(sprintId);
    }

    @PutMapping
    public SprintBacklogResponse modifier(@PathVariable Long sprintId,
                                          @Valid @RequestBody SprintBacklogRequest request) {
        return sprintBacklogService.modifier(sprintId, request);
    }

    @PostMapping("/user-stories/{userStoryId}")
    public SprintBacklogResponse ajouterUserStory(@PathVariable Long sprintId,
                                                  @PathVariable Long userStoryId) {
        return sprintBacklogService.ajouterUserStory(sprintId, userStoryId);
    }

    @DeleteMapping("/user-stories/{userStoryId}")
    public SprintBacklogResponse retirerUserStory(@PathVariable Long sprintId,
                                                  @PathVariable Long userStoryId) {
        return sprintBacklogService.retirerUserStory(sprintId, userStoryId);
    }
}
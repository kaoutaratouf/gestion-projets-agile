package com.example.GestiondeProjetsAgile.controller;




import com.example.GestiondeProjetsAgile.dto.request.TaskAssignationRequest;
import com.example.GestiondeProjetsAgile.dto.request.TaskRequest;
import com.example.GestiondeProjetsAgile.dto.request.TaskStatutRequest;
import com.example.GestiondeProjetsAgile.dto.response.TaskResponse;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import com.example.GestiondeProjetsAgile.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/product-backlogs/{backlogId}/user-stories/{userStoryId}/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping
    public ResponseEntity<TaskResponse> create(
            @PathVariable("backlogId") Long backlogId,
            @PathVariable("userStoryId") Long userStoryId,
            @Valid @RequestBody TaskRequest request) {

        TaskResponse created = service.create(backlogId, userStoryId, request);

        return ResponseEntity.status(201).body(created);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> findAll(@PathVariable("backlogId") Long backlogId,
                                                      @PathVariable("userStoryId") Long userStoryId,
                                                      @RequestParam(name = "statut", required = false) Statut statut,
                                                      @RequestParam(name = "assigneId", required = false) Long assigneId) {
        return ResponseEntity.ok(service.findAll(backlogId, userStoryId, statut, assigneId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> findById(@PathVariable("backlogId") Long backlogId,
                                                 @PathVariable("userStoryId") Long userStoryId,
                                                 @PathVariable("id") Long id) {
        return ResponseEntity.ok(service.findById(backlogId, userStoryId, id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(@PathVariable("backlogId") Long backlogId,
                                               @PathVariable("userStoryId") Long userStoryId,
                                               @PathVariable("id") Long id,
                                               @Valid @RequestBody TaskRequest request) {
        return ResponseEntity.ok(service.update(backlogId, userStoryId, id, request));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<TaskResponse> changeStatut(@PathVariable("backlogId") Long backlogId,
                                                     @PathVariable("userStoryId") Long userStoryId,
                                                     @PathVariable("id") Long id,
                                                     @Valid @RequestBody TaskStatutRequest request) {
        return ResponseEntity.ok(service.changeStatut(backlogId, userStoryId, id, request.statut()));
    }

    @PatchMapping("/{id}/assignation")
    public ResponseEntity<TaskResponse> assigner(@PathVariable("backlogId") Long backlogId,
                                                 @PathVariable("userStoryId") Long userStoryId,
                                                 @PathVariable("id") Long id,
                                                 @RequestBody TaskAssignationRequest request) {
        return ResponseEntity.ok(service.assigner(backlogId, userStoryId, id, request.assigneId()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("backlogId") Long backlogId,
                                       @PathVariable("userStoryId") Long userStoryId,
                                       @PathVariable("id") Long id) {
        service.delete(backlogId, userStoryId, id);
        return ResponseEntity.noContent().build(); // 204
    }
}

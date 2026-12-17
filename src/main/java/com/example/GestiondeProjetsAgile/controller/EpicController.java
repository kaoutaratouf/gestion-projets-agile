package com.example.GestiondeProjetsAgile.controller;

import com.example.GestiondeProjetsAgile.dto.request.EpicRequest;
import com.example.GestiondeProjetsAgile.dto.response.EpicResponse;
import com.example.GestiondeProjetsAgile.service.EpicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EpicController {

    private final EpicService epicService;

    @PostMapping("/epics")
    public ResponseEntity<EpicResponse> creer(@Valid @RequestBody EpicRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(epicService.creer(request));
    }

    @GetMapping("/backlogs/{backlogId}/epics")
    public ResponseEntity<List<EpicResponse>> listerParBacklog(@PathVariable("backlogId") Long backlogId) {
        return ResponseEntity.ok(epicService.listerParBacklog(backlogId));
    }

    @GetMapping("/epics/{id}")
    public ResponseEntity<EpicResponse> trouverParId(@PathVariable("id") Long id) {
        return ResponseEntity.ok(epicService.trouverParId(id));
    }

    @PutMapping("/epics/{id}")
    public ResponseEntity<EpicResponse> modifier(@PathVariable("id") Long id,
                                                 @Valid @RequestBody EpicRequest request) {
        return ResponseEntity.ok(epicService.modifier(id, request));
    }

    @DeleteMapping("/epics/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable("id") Long id) {
        epicService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
package com.example.GestiondeProjetsAgile.controller;



import com.example.GestiondeProjetsAgile.dto.response.UserStoryResponse;
import com.example.GestiondeProjetsAgile.entity.enums.Priorite;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import com.example.GestiondeProjetsAgile.dto.request.UserStoryRequest;
import com.example.GestiondeProjetsAgile.dto.request.StatutRequest;
import com.example.GestiondeProjetsAgile.dto.request.RangRequest;
import com.example.GestiondeProjetsAgile.service.UserStoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/product-backlogs/{backlogId}/user-stories")
@RequiredArgsConstructor
public class UserStoryController {

    private final UserStoryService service;

    @PostMapping
    public ResponseEntity<UserStoryResponse> create(@PathVariable("backlogId") Long backlogId,
                                                    @Valid @RequestBody UserStoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(backlogId, request));
    }

    @GetMapping
    public ResponseEntity<List<UserStoryResponse>> findAll(
            @PathVariable("backlogId") Long backlogId,
            @RequestParam(name = "statut", required = false) Statut statut,
            @RequestParam(name = "priorite", required = false) Priorite priorite,
            @RequestParam(name = "epicId", required = false) Long epicId) {
        return ResponseEntity.ok(service.findAll(backlogId, statut, priorite, epicId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserStoryResponse> findById(@PathVariable("backlogId") Long backlogId,
                                                      @PathVariable("id") Long id) {
        return ResponseEntity.ok(service.findById(backlogId, id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserStoryResponse> update(@PathVariable("backlogId") Long backlogId,
                                                    @PathVariable("id") Long id,
                                                    @Valid @RequestBody UserStoryRequest request) {
        return ResponseEntity.ok(service.update(backlogId, id, request));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<UserStoryResponse> changeStatut(@PathVariable("backlogId") Long backlogId,
                                                          @PathVariable("id") Long id,
                                                          @Valid @RequestBody StatutRequest request) {
        return ResponseEntity.ok(service.changeStatut(backlogId, id, request.statut()));
    }

    @PatchMapping("/{id}/rang")
    public ResponseEntity<UserStoryResponse> changeRang(@PathVariable("backlogId") Long backlogId,
                                                        @PathVariable("id") Long id,
                                                        @Valid @RequestBody RangRequest request) {
        return ResponseEntity.ok(service.changeRang(backlogId, id, request.rang()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("backlogId") Long backlogId,
                                       @PathVariable("id") Long id) {
        service.delete(backlogId, id);
        return ResponseEntity.noContent().build();
    }
}

package com.example.GestiondeProjetsAgile.controller;

import com.example.GestiondeProjetsAgile.dto.request.BacklogRequest;
import com.example.GestiondeProjetsAgile.dto.response.BacklogResponse;
import com.example.GestiondeProjetsAgile.service.ProductBacklogService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/backlogs")
public class ProductBacklogController {

    private final ProductBacklogService backlogService;

    public ProductBacklogController(ProductBacklogService backlogService) {
        this.backlogService = backlogService;
    }

    // GET /api/backlogs
    @GetMapping
    public ResponseEntity<List<BacklogResponse>> getAll() {
        return ResponseEntity.ok(backlogService.findAll());
    }

    // GET /api/backlogs/{id}
    @GetMapping("/{id}")
    public ResponseEntity<BacklogResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(backlogService.findById(id));
    }

    // POST /api/backlogs
    @PostMapping
    public ResponseEntity<BacklogResponse> create(@Valid @RequestBody BacklogRequest request) {
        BacklogResponse created = backlogService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /api/backlogs/{id}
    @PutMapping("/{id}")
    public ResponseEntity<BacklogResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody BacklogRequest request) {
        return ResponseEntity.ok(backlogService.update(id, request));
    }

    // DELETE /api/backlogs/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        backlogService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
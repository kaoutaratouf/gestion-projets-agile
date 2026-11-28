package com.example.GestiondeProjetsAgile.controller;

import com.example.GestiondeProjetsAgile.dto.response.BacklogResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.GestiondeProjetsAgile.service.ProductBacklogService;

import java.util.List;

@RestController
@RequestMapping("/api/backlogs")
public class ProductBacklogController {

    private final ProductBacklogService backlogService;

    public ProductBacklogController(ProductBacklogService backlogService) {
        this.backlogService = backlogService;
    }

    @GetMapping
    public List<BacklogResponse> getAll() {
        return backlogService.findAll();
    }
}

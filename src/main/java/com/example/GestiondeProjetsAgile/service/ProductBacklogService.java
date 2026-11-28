package com.example.GestiondeProjetsAgile.service;


import com.example.GestiondeProjetsAgile.dto.response.BacklogResponse;

import java.util.List;

public interface ProductBacklogService {
    List<BacklogResponse> findAll();
}

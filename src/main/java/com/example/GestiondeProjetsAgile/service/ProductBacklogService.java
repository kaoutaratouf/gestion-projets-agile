package com.example.GestiondeProjetsAgile.service;


import com.example.GestiondeProjetsAgile.dto.request.BacklogRequest;
import com.example.GestiondeProjetsAgile.dto.response.BacklogResponse;

import java.util.List;

public interface ProductBacklogService {
    List<BacklogResponse> findAll();
    BacklogResponse create(BacklogRequest request);
    BacklogResponse findById(Long id);
    BacklogResponse update(Long id, BacklogRequest request);
    void delete(Long id);


}

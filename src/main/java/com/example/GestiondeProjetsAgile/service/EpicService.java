package com.example.GestiondeProjetsAgile.service;

import com.example.GestiondeProjetsAgile.dto.request.EpicRequest;
import com.example.GestiondeProjetsAgile.dto.response.EpicResponse;

import java.util.List;

public interface EpicService {
    EpicResponse creer(EpicRequest request);
    List<EpicResponse> listerParBacklog(Long backlogId);
    EpicResponse trouverParId(Long id);
    EpicResponse modifier(Long id, EpicRequest request);
    void supprimer(Long id);
}
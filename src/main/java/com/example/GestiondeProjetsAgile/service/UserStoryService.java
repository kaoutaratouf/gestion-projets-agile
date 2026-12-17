package com.example.GestiondeProjetsAgile.service;



import com.example.GestiondeProjetsAgile.dto.request.UserStoryRequest;
import com.example.GestiondeProjetsAgile.dto.response.UserStoryResponse;
import com.example.GestiondeProjetsAgile.entity.enums.Priorite;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import java.util.List;

public interface UserStoryService {
    UserStoryResponse create(Long backlogId, UserStoryRequest request);
    List<UserStoryResponse> findAll(Long backlogId, Statut statut, Priorite priorite, Long epicId);
    UserStoryResponse findById(Long backlogId, Long id);
    UserStoryResponse update(Long backlogId, Long id, UserStoryRequest request);
    UserStoryResponse changeStatut(Long backlogId, Long id, Statut statut);
    UserStoryResponse changeRang(Long backlogId, Long id, int rang);
    void delete(Long backlogId, Long id);
}


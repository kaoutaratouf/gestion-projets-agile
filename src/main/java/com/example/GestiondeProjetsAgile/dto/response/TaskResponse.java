package com.example.GestiondeProjetsAgile.dto.response;



import com.example.GestiondeProjetsAgile.entity.enums.Statut;

public record TaskResponse(
        Long id, String titre, String description, Statut statut,
        Integer heuresEstimees, Integer heuresRestantes,
        Long userStoryId, Long assigneId, String assigneNom
) {}


package com.example.GestiondeProjetsAgile.dto.response;

import lombok.Builder;

import java.time.LocalDateTime;
@Builder
public record BacklogResponse(
        Long id,
        String nom,
        String description,
        LocalDateTime dateCreation,
        int nombreEpics
) {}

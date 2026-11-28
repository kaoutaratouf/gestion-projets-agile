package com.example.GestiondeProjetsAgile.dto.response;

import java.time.LocalDateTime;

public record BacklogResponse(
        Long id,
        String nom,
        String description,
        LocalDateTime dateCreation,
        int nombreEpics
) {}

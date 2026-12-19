package com.example.GestiondeProjetsAgile.dto.request;



import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import jakarta.validation.constraints.NotNull;

public record TaskStatutRequest(@NotNull Statut statut) {}

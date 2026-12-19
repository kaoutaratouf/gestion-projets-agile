package com.example.GestiondeProjetsAgile.dto.request;



import jakarta.validation.constraints.*;

public record TaskRequest(
        @NotBlank @Size(max = 255) String titre,
        @Size(max = 2000) String description,
        @PositiveOrZero Integer heuresEstimees,
        @PositiveOrZero Integer heuresRestantes, // null = inchangé (ou = heuresEstimees à la création)
        Long assigneId                            // null = non assignée
) {}


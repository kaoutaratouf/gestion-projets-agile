package com.example.GestiondeProjetsAgile.dto.request;
import com.example.GestiondeProjetsAgile.entity.enums.Priorite;
import jakarta.validation.constraints.*;

public record UserStoryRequest(
        @NotBlank @Size(max = 255) String titre,
        @NotBlank @Size(max = 255) String asA,
        @NotBlank @Size(max = 1000) String iWantTo,
        @NotBlank @Size(max = 1000) String soThat,
        @Size(max = 4000) String criteresAcceptation,
        @NotNull Priorite priorite,
        Long epicId // null = epic par défaut
) {}


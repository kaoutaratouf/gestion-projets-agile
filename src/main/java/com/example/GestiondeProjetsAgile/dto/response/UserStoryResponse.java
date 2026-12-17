package com.example.GestiondeProjetsAgile.dto.response;



import com.example.GestiondeProjetsAgile.entity.enums.Priorite;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import com.example.GestiondeProjetsAgile.entity.*;
import java.time.LocalDate;

public record UserStoryResponse(
        Long id, String titre, String asA, String iWantTo, String soThat,
        String recit, String criteresAcceptation, Priorite priorite,
        Integer rang, Statut statut,
        LocalDate dateTerminaison, Long epicId, String epicTitre
) {}

package com.example.GestiondeProjetsAgile.repository;

import com.example.GestiondeProjetsAgile.entity.Sprint;
import com.example.GestiondeProjetsAgile.entity.enums.StatutSprint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SprintRepository extends JpaRepository<Sprint, Long> {

    List<Sprint> findByProjetIdOrderByDateDebutAsc(Long projetId);

    boolean existsByProjetIdAndStatut(Long projetId, StatutSprint statut);
}
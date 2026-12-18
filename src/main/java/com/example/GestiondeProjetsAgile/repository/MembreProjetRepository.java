package com.example.GestiondeProjetsAgile.repository;

import com.example.GestiondeProjetsAgile.entity.MembreProjet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
public interface MembreProjetRepository extends JpaRepository<MembreProjet, Long> {

    List<MembreProjet> findByProjetId(Long projetId);

    Optional<MembreProjet> findByIdAndProjetId(Long id, Long projetId);

    boolean existsByProjetIdAndUserId(Long projetId, Long userId);
    Optional<MembreProjet> findByProjetIdAndUserId(Long projetId, Long userId);
    @EntityGraph(attributePaths = "projet")
    List<MembreProjet> findByUserId(Long userId);
}
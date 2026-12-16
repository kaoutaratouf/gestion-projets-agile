package com.example.GestiondeProjetsAgile.repository;

import com.example.GestiondeProjetsAgile.entity.JournalProjet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JournalProjetRepository extends JpaRepository<JournalProjet, Long> {

    Page<JournalProjet> findByProjetIdOrderByDateActionDesc(Long projetId, Pageable pageable);
}

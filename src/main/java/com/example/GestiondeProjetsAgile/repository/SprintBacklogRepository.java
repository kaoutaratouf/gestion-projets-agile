package com.example.GestiondeProjetsAgile.repository;

import com.example.GestiondeProjetsAgile.entity.SprintBacklog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SprintBacklogRepository extends JpaRepository<SprintBacklog, Long> {

    Optional<SprintBacklog> findBySprintId(Long sprintId);
}
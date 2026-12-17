
package com.example.GestiondeProjetsAgile.repository;

import com.example.GestiondeProjetsAgile.entity.Epic;
import com.example.GestiondeProjetsAgile.entity.UserStory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EpicRepository extends JpaRepository<Epic, Long> {

    // Lister les epics d'un backlog
    List<Epic> findByBacklogId(Long backlogId);

    // Vérifier s'il existe déjà un epic par défaut dans un backlog
    Optional<Epic> findByBacklogIdAndParDefautTrue(Long backlogId);


    Optional<Epic> findByIdAndBacklogId(Long id, Long backlogId);
}

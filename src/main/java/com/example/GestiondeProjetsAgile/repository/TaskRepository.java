package com.example.GestiondeProjetsAgile.repository;

import com.example.GestiondeProjetsAgile.entity.Task;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;

public interface TaskRepository extends JpaRepository<Task, Long> {

    @Query("""
        select t from Task t left join fetch t.assigne
        where t.userStory.id = :userStoryId
          and (:statut is null or t.statut = :statut)
          and (:assigneId is null or t.assigne.id = :assigneId)
        order by t.id
        """)
    List<Task> search(@Param("userStoryId") Long userStoryId,
                      @Param("statut") Statut statut,
                      @Param("assigneId") Long assigneId);

    Optional<Task> findByIdAndUserStoryId(Long id, Long userStoryId);
}

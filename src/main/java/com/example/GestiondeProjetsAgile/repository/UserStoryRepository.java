package com.example.GestiondeProjetsAgile.repository;



import com.example.GestiondeProjetsAgile.entity.enums.Priorite;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import com.example.GestiondeProjetsAgile.entity.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;

public interface UserStoryRepository extends JpaRepository<UserStory, Long> {

    @Query("""
        select u from UserStory u join fetch u.epic e
        where e.backlog.id = :backlogId
          and (:statut is null or u.statut = :statut)
          and (:priorite is null or u.priorite = :priorite)
          and (:epicId is null or e.id = :epicId)
        order by u.rang
        """)
    List<UserStory> search(@Param("backlogId") Long backlogId,
                           @Param("statut") Statut statut,
                           @Param("priorite") Priorite priorite,
                           @Param("epicId") Long epicId);

    Optional<UserStory> findByIdAndEpicBacklogId(
            Long id,
            Long backlogId
    );

    @Query("select coalesce(max(u.rang), 0) from UserStory u where u.epic.backlog.id = :backlogId")
    int findMaxRang(@Param("backlogId") Long backlogId);
}


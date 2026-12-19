package com.example.GestiondeProjetsAgile.entity;

import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sprint_backlog")
@Getter
@Setter
@NoArgsConstructor
public class SprintBacklog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    // Côté propriétaire de la relation 1-1 avec Sprint
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sprint_id", nullable = false, unique = true)
    @ToString.Exclude
    private Sprint sprint;

    // Agrégation "sélectionne" : 0..* UserStory --- 0..1 SprintBacklog
    // Pas de cascade : une UserStory existe indépendamment du sprint
    @OneToMany(mappedBy = "sprintBacklog")
    @ToString.Exclude
    private List<UserStory> userStories = new ArrayList<>();

    public void addUserStory(UserStory us) {
        userStories.add(us);
        us.setSprintBacklog(this);
    }

    public void removeUserStory(UserStory us) {
        userStories.remove(us);
        us.setSprintBacklog(null);
    }

    // + int getPointsRestants()
    public int getPointsRestants() {
        return userStories.stream()
                .filter(us -> us.getStatut() != Statut.DONE)
                .mapToInt(us -> us.getStoryPoints() == null ? 0 : us.getStoryPoints())
                .sum();
    }
}
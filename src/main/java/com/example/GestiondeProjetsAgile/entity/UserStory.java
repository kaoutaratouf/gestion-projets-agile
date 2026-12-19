package com.example.GestiondeProjetsAgile.entity;

import com.example.GestiondeProjetsAgile.entity.enums.Priorite;
import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "user_stories")
@Getter @Setter
public class UserStory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    private String asA;

    @Column(length = 1000)
    private String iWantTo;

    @Column(length = 1000)
    private String soThat;

    @Column(length = 4000)
    private String criteresAcceptation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priorite priorite;

    private Integer rang;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Statut statut = Statut.TO_DO;

    // Ajouté : présent dans le diagramme, utilisé par getPointsRestants()
    private Integer storyPoints;

    private LocalDate dateTerminaison;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "epic_id")
    private Epic epic;

    // Ajouté : agrégation "sélectionne" (0..1 côté SprintBacklog)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sprint_backlog_id")
    private SprintBacklog sprintBacklog;

    public String getRecit() {
        return "En tant que " + asA + ", je veux " + iWantTo + " afin de " + soThat;
    }
}
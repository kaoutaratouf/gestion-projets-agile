package com.example.GestiondeProjetsAgile.entity;

import com.example.GestiondeProjetsAgile.entity.enums.StatutSprint;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "sprint")
@Getter
@Setter
@NoArgsConstructor
public class Sprint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nom;

    @Column(length = 1000)
    private String objectif;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutSprint statut = StatutSprint.PLANIFIE;

    // Composition "planifie" : 1 Project --- 0..* Sprint
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "projet_id", nullable = false)
    @ToString.Exclude
    private Project projet;

    // Composition "possède" : 1 Sprint --- 1 SprintBacklog
    @OneToOne(mappedBy = "sprint", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private SprintBacklog sprintBacklog;

    // Garde la cohérence bidirectionnelle
    public void setSprintBacklog(SprintBacklog sprintBacklog) {
        this.sprintBacklog = sprintBacklog;
        if (sprintBacklog != null) {
            sprintBacklog.setSprint(this);
        }
    }
}
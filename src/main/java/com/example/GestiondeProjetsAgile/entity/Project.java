package com.example.GestiondeProjetsAgile.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projet")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nom;

    @Column(length = 1000)
    private String description;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    // Composition "possède" : 1 Projet <-> 1 ProductBacklog
    @OneToOne(mappedBy = "projet", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private ProductBacklog productBacklog;

    // Garde la cohérence bidirectionnelle
    public void setProductBacklog(ProductBacklog productBacklog) {
        this.productBacklog = productBacklog;
        if (productBacklog != null) {
            productBacklog.setProjet(this);
        }
    }

    // Association "participe à" via MembreProjet
    @OneToMany(mappedBy = "projet", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @Builder.Default
    private List<MembreProjet> membres = new ArrayList<>();

    // Composition "planifie" : 1 Projet --- 0..* Sprint
    @OneToMany(mappedBy = "projet", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @Builder.Default
    private List<Sprint> sprints = new ArrayList<>();

    public void addSprint(Sprint sprint) {
        sprints.add(sprint);
        sprint.setProjet(this);
    }

    public void removeSprint(Sprint sprint) {
        sprints.remove(sprint);
        sprint.setProjet(null);
    }
}
package com.example.GestiondeProjetsAgile.entity;

import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "epic")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Epic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Statut statut = Statut.TO_DO;

    @Column(name = "par_defaut", nullable = false)
    private boolean parDefaut;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "backlog_id", nullable = false)
    private ProductBacklog backlog;
}
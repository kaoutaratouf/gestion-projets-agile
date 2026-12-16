package com.example.GestiondeProjetsAgile.entity;

import com.example.GestiondeProjetsAgile.entity.enums.ActionJournal;
import com.example.GestiondeProjetsAgile.entity.enums.StatutJournal;
import com.example.GestiondeProjetsAgile.entity.enums.TypeEntite;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * One line of the project journal.
 * No foreign key on purpose: the history must survive the deletion of the project.
 */
@Entity
@Table(name = "journal_projet",
        indexes = @Index(name = "idx_journal_projet_id", columnList = "projet_id"))
@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class JournalProjet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String utilisateur;

    @Column(nullable = false, length = 30)
    private String role;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ActionJournal action;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TypeEntite entite;

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "projet_id")
    private Long projetId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private StatutJournal statut;

    @Column(length = 500)
    private String details;

    @Column(name = "adresse_ip", length = 45)
    private String adresseIp;

    @Column(name = "date_action", nullable = false, updatable = false)
    private Instant dateAction;

    @PrePersist
    void avantInsertion() {
        if (dateAction == null) {
            dateAction = Instant.now();
        }
    }
}

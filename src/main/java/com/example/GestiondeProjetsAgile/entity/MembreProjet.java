package com.example.GestiondeProjetsAgile.entity;

import com.example.GestiondeProjetsAgile.entity.enums.RoleProjet;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(
        name = "membre_projet",
        uniqueConstraints = @UniqueConstraint(columnNames = {"projet_id", "user_id"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MembreProjet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "projet_id", nullable = false)
    @ToString.Exclude
    private Project projet;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleProjet role;

    private LocalDate dateAjout;

    @PrePersist
    void onCreate() {
        if (dateAjout == null) {
            dateAjout = LocalDate.now();
        }
    }
}
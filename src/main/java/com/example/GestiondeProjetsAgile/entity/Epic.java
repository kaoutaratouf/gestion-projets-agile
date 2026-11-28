package com.example.GestiondeProjetsAgile.entity;

import com.example.GestiondeProjetsAgile.entity.enums.Statut;
import jakarta.persistence.*;

@Entity
@Table(name = "epic")
public class Epic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Statut statut = Statut.TO_DO;

    @Column(name = "par_defaut", nullable = false)
    private boolean parDefaut = false;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "backlog_id", nullable = false)
    private ProductBacklog backlog;

    public Long getId() { return id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Statut getStatut() { return statut; }
    public void setStatut(Statut statut) { this.statut = statut; }
    public boolean isParDefaut() { return parDefaut; }
    public void setParDefaut(boolean parDefaut) { this.parDefaut = parDefaut; }
    public ProductBacklog getBacklog() { return backlog; }
    public void setBacklog(ProductBacklog backlog) { this.backlog = backlog; }
}

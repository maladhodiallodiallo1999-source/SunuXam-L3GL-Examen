package com.sunuxam.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "candidatures")
public class Candidature extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidat_id", nullable = false)
    private User candidat;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concours_id", nullable = false)
    private Concours concours;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutCandidature statut = StatutCandidature.EN_ATTENTE;

    @Enumerated(EnumType.STRING)
    @Column(name = "resultat")
    private ResultatConcours resultat;

    @Column(name = "chemin_cv")
    private String cheminCv;

    @Column(name = "chemin_photo")
    private String cheminPhoto;

    @Column(name = "chemin_diplome")
    private String cheminDiplome;
}
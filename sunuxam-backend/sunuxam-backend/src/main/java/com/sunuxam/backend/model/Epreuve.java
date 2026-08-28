package com.sunuxam.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "epreuves")
public class Epreuve extends BaseEntity {

    @NotBlank
    @Column(nullable = false)
    private String nom;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Double coefficient;

    @NotNull
    @Positive
    @Column(name = "duree_minutes", nullable = false)
    private Integer dureeMinutes;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concours_id", nullable = false)
    private Concours concours;
}
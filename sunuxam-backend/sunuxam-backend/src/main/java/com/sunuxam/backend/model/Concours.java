package com.sunuxam.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "concours")
public class Concours extends BaseEntity {

    @NotBlank
    @Column(nullable = false)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NotNull
    @Column(name = "date_limite", nullable = false)
    private LocalDate dateLimite;

    @NotNull
    @Column(name = "date_deliberation", nullable = false)
    private LocalDate dateDeliberation;

    @Column(name = "resultats_publies", nullable = false)
    private boolean resultatsPublies = false;

    @OneToMany(mappedBy = "concours", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Epreuve> epreuves = new ArrayList<>();
}
package com.sunuxam.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CandidatureResponse {
    private Long id;
    private Long candidatId;
    private String candidatNomComplet;
    private Long concoursId;
    private String concoursTitre;
    private String statut;
    private String resultat;
}
package com.sunuxam.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NoteResponse {
    private Long id;
    private Long candidatureId;
    private String epreuveNom;
    private Double valeur;
}
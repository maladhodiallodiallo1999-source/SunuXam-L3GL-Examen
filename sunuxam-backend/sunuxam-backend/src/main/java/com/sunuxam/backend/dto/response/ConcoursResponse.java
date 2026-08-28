package com.sunuxam.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class ConcoursResponse {
    private Long id;
    private String titre;
    private String description;
    private LocalDate dateLimite;
    private LocalDate dateDeliberation;
    private boolean resultatsPublies;
}
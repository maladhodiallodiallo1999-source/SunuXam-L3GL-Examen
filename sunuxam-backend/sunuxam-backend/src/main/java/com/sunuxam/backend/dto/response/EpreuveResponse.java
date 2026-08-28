package com.sunuxam.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EpreuveResponse {
    private Long id;
    private String nom;
    private Double coefficient;
    private Integer dureeMinutes;
    private Long concoursId;
}
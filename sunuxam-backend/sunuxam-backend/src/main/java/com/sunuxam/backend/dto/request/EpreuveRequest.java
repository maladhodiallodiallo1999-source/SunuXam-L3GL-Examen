package com.sunuxam.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EpreuveRequest {

    @NotBlank
    private String nom;

    @NotNull
    @Positive
    private Double coefficient;

    @NotNull
    @Positive
    private Integer dureeMinutes;
}
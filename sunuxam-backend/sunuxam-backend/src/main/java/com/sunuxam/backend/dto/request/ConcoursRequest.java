package com.sunuxam.backend.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ConcoursRequest {

    @NotBlank
    private String titre;

    private String description;

    @NotNull
    @FutureOrPresent
    private LocalDate dateLimite;

    @NotNull
    @FutureOrPresent
    private LocalDate dateDeliberation;
}
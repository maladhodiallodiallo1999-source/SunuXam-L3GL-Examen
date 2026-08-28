package com.sunuxam.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AuthResponse {
    private Long id;
    private String token;
    private String email;
    private String nom;
    private String prenom;
    private String role;
}
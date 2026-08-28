package com.sunuxam.backend.service;

import com.sunuxam.backend.dto.request.LoginRequest;
import com.sunuxam.backend.dto.request.RegisterRequest;
import com.sunuxam.backend.dto.response.AuthResponse;
import com.sunuxam.backend.model.Role;
import com.sunuxam.backend.model.User;
import com.sunuxam.backend.repository.UserRepository;
import com.sunuxam.backend.security.JwtService;
import com.sunuxam.backend.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Un compte existe déjà avec cet email.");
        }

        User user = new User();
        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setEmail(request.getEmail());
        user.setTelephone(request.getTelephone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.CANDIDAT);

        userRepository.save(user);

        String token = jwtService.generateToken(new UserPrincipal(user));
        return new AuthResponse(user.getId(), token, user.getEmail(), user.getNom(), user.getPrenom(), user.getRole().name());
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable."));

        String token = jwtService.generateToken(new UserPrincipal(user));
        return new AuthResponse(user.getId(), token, user.getEmail(), user.getNom(), user.getPrenom(), user.getRole().name());
    }
}
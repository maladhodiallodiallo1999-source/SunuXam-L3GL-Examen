package com.sunuxam.backend.service;

import com.sunuxam.backend.dto.request.UserRequest;
import com.sunuxam.backend.dto.response.UserResponse;
import com.sunuxam.backend.model.User;
import com.sunuxam.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private static final String DEFAULT_PASSWORD = "sunuxam2026";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public List<UserResponse> getAll() {
        return userRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public UserResponse getById(Long id) {
        return toResponse(findByIdOrThrow(id));
    }

    public UserResponse create(UserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Un compte existe déjà avec cet email.");
        }

        User user = new User();
        applyRequest(user, request);
        user.setPassword(passwordEncoder.encode(DEFAULT_PASSWORD));
        userRepository.save(user);
        return toResponse(user);
    }

    public UserResponse update(Long id, UserRequest request) {
        User user = findByIdOrThrow(id);
        applyRequest(user, request);
        userRepository.save(user);
        return toResponse(user);
    }

    public void delete(Long id) {
        User user = findByIdOrThrow(id);
        userRepository.delete(user);
    }

    private User findByIdOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable avec l'id : " + id));
    }

    private void applyRequest(User user, UserRequest request) {
        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setEmail(request.getEmail());
        user.setTelephone(request.getTelephone());
        user.setRole(request.getRole());
    }

    private UserResponse toResponse(User u) {
        return new UserResponse(u.getId(), u.getNom(), u.getPrenom(), u.getEmail(), u.getTelephone(), u.getRole().name());
    }
}
package com.sunuxam.backend.controller;

import com.sunuxam.backend.dto.request.ConcoursRequest;
import com.sunuxam.backend.dto.response.ConcoursResponse;
import com.sunuxam.backend.service.ConcoursService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/concours")
@RequiredArgsConstructor
public class ConcoursController {

    private final ConcoursService concoursService;

    @GetMapping
    public ResponseEntity<List<ConcoursResponse>> getAll() {
        return ResponseEntity.ok(concoursService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConcoursResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(concoursService.getById(id));
    }

    @PostMapping
    public ResponseEntity<ConcoursResponse> create(@Valid @RequestBody ConcoursRequest request) {
        return ResponseEntity.ok(concoursService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConcoursResponse> update(@PathVariable Long id, @Valid @RequestBody ConcoursRequest request) {
        return ResponseEntity.ok(concoursService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        concoursService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/publier-resultats")
    public ResponseEntity<Void> publierResultats(@PathVariable Long id) {
        concoursService.publierResultats(id);
        return ResponseEntity.noContent().build();
    }
}
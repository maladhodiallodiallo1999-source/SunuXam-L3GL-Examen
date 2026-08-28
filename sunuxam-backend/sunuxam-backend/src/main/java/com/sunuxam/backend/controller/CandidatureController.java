package com.sunuxam.backend.controller;

import com.sunuxam.backend.dto.response.CandidatureResponse;
import com.sunuxam.backend.model.StatutCandidature;
import com.sunuxam.backend.service.CandidatureService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/candidatures")
@RequiredArgsConstructor
public class CandidatureController {

    private final CandidatureService candidatureService;

    @PostMapping(value = "/deposer", consumes = "multipart/form-data")
    public ResponseEntity<CandidatureResponse> deposer(
            @RequestParam Long candidatId,
            @RequestParam Long concoursId,
            @RequestParam MultipartFile cv,
            @RequestParam MultipartFile photo,
            @RequestParam MultipartFile diplome) {

        return ResponseEntity.ok(candidatureService.deposer(candidatId, concoursId, cv, photo, diplome));
    }

    @GetMapping("/candidat/{candidatId}")
    public ResponseEntity<List<CandidatureResponse>> getByCandidat(@PathVariable Long candidatId) {
        return ResponseEntity.ok(candidatureService.getByCandidat(candidatId));
    }

    @GetMapping("/concours/{concoursId}")
    public ResponseEntity<List<CandidatureResponse>> getByConcours(@PathVariable Long concoursId) {
        return ResponseEntity.ok(candidatureService.getByConcours(concoursId));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<CandidatureResponse> changerStatut(@PathVariable Long id, @RequestParam StatutCandidature statut) {
        return ResponseEntity.ok(candidatureService.changerStatut(id, statut));
    }
}
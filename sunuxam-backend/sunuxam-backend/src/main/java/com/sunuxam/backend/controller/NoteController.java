package com.sunuxam.backend.controller;

import com.sunuxam.backend.dto.request.NoteRequest;
import com.sunuxam.backend.dto.response.NoteResponse;
import com.sunuxam.backend.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    @PostMapping
    public ResponseEntity<NoteResponse> saisir(@Valid @RequestBody NoteRequest request) {
        return ResponseEntity.ok(noteService.saisir(request));
    }

    @GetMapping("/candidature/{candidatureId}")
    public ResponseEntity<List<NoteResponse>> getByCandidature(@PathVariable Long candidatureId) {
        return ResponseEntity.ok(noteService.getByCandidature(candidatureId));
    }
}
package com.sunuxam.backend.controller;

import com.sunuxam.backend.dto.request.EpreuveRequest;
import com.sunuxam.backend.dto.response.EpreuveResponse;
import com.sunuxam.backend.service.EpreuveService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/concours/{concoursId}/epreuves")
@RequiredArgsConstructor
public class EpreuveController {

    private final EpreuveService epreuveService;

    @GetMapping
    public ResponseEntity<List<EpreuveResponse>> getByConcours(@PathVariable Long concoursId) {
        return ResponseEntity.ok(epreuveService.getByConcours(concoursId));
    }

    @PostMapping
    public ResponseEntity<EpreuveResponse> create(@PathVariable Long concoursId, @Valid @RequestBody EpreuveRequest request) {
        return ResponseEntity.ok(epreuveService.create(concoursId, request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EpreuveResponse> update(@PathVariable Long concoursId, @PathVariable Long id, @Valid @RequestBody EpreuveRequest request) {
        return ResponseEntity.ok(epreuveService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long concoursId, @PathVariable Long id) {
        epreuveService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
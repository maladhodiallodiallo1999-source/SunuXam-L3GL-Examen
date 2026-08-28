package com.sunuxam.backend.service;

import com.sunuxam.backend.dto.request.NoteRequest;
import com.sunuxam.backend.dto.response.NoteResponse;
import com.sunuxam.backend.model.Candidature;
import com.sunuxam.backend.model.Epreuve;
import com.sunuxam.backend.model.Note;
import com.sunuxam.backend.repository.CandidatureRepository;
import com.sunuxam.backend.repository.EpreuveRepository;
import com.sunuxam.backend.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;
    private final CandidatureRepository candidatureRepository;
    private final EpreuveRepository epreuveRepository;

    public NoteResponse saisir(NoteRequest request) {
        Candidature candidature = candidatureRepository.findById(request.getCandidatureId())
                .orElseThrow(() -> new IllegalArgumentException("Candidature introuvable."));
        Epreuve epreuve = epreuveRepository.findById(request.getEpreuveId())
                .orElseThrow(() -> new IllegalArgumentException("Épreuve introuvable."));

        Note note = new Note();
        note.setCandidature(candidature);
        note.setEpreuve(epreuve);
        note.setValeur(request.getValeur());

        noteRepository.save(note);
        return toResponse(note);
    }

    public List<NoteResponse> getByCandidature(Long candidatureId) {
        return noteRepository.findByCandidatureId(candidatureId).stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Calcule la moyenne pondérée d'une candidature à partir de ses notes
     * et des coefficients de chaque épreuve.
     */
    public double calculerMoyenne(Long candidatureId) {
        List<Note> notes = noteRepository.findByCandidatureId(candidatureId);

        if (notes.isEmpty()) {
            return 0.0;
        }

        double totalPoints = 0;
        double totalCoefficients = 0;

        for (Note note : notes) {
            double coefficient = note.getEpreuve().getCoefficient();
            totalPoints += note.getValeur() * coefficient;
            totalCoefficients += coefficient;
        }

        return totalPoints / totalCoefficients;
    }

    private NoteResponse toResponse(Note n) {
        return new NoteResponse(n.getId(), n.getCandidature().getId(), n.getEpreuve().getNom(), n.getValeur());
    }
}
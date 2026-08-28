package com.sunuxam.backend.service;

import com.sunuxam.backend.dto.request.ConcoursRequest;
import com.sunuxam.backend.dto.response.ConcoursResponse;
import com.sunuxam.backend.model.Candidature;
import com.sunuxam.backend.model.Concours;
import com.sunuxam.backend.model.ResultatConcours;
import com.sunuxam.backend.repository.CandidatureRepository;
import com.sunuxam.backend.repository.ConcoursRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConcoursService {

    private final ConcoursRepository concoursRepository;
    private final CandidatureRepository candidatureRepository;
    private final NoteService noteService;

    public List<ConcoursResponse> getAll() {
        return concoursRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ConcoursResponse getById(Long id) {
        Concours concours = findByIdOrThrow(id);
        return toResponse(concours);
    }

    public ConcoursResponse create(ConcoursRequest request) {
        Concours concours = new Concours();
        applyRequest(concours, request);
        concoursRepository.save(concours);
        return toResponse(concours);
    }

    public ConcoursResponse update(Long id, ConcoursRequest request) {
        Concours concours = findByIdOrThrow(id);
        applyRequest(concours, request);
        concoursRepository.save(concours);
        return toResponse(concours);
    }

    public void delete(Long id) {
        Concours concours = findByIdOrThrow(id);
        concoursRepository.delete(concours);
    }

    public void publierResultats(Long id) {
        Concours concours = findByIdOrThrow(id);

        List<Candidature> candidatures = candidatureRepository.findByConcoursId(id);
        for (Candidature candidature : candidatures) {
            double moyenne = noteService.calculerMoyenne(candidature.getId());
            candidature.setResultat(moyenne >= 10.0 ? ResultatConcours.ADMIS : ResultatConcours.LISTE_ATTENTE);
            candidatureRepository.save(candidature);
        }

        concours.setResultatsPublies(true);
        concoursRepository.save(concours);
    }

    private Concours findByIdOrThrow(Long id) {
        return concoursRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Concours introuvable avec l'id : " + id));
    }

    private void applyRequest(Concours concours, ConcoursRequest request) {
        concours.setTitre(request.getTitre());
        concours.setDescription(request.getDescription());
        concours.setDateLimite(request.getDateLimite());
        concours.setDateDeliberation(request.getDateDeliberation());
    }

    private ConcoursResponse toResponse(Concours c) {
        return new ConcoursResponse(c.getId(), c.getTitre(), c.getDescription(),
                c.getDateLimite(), c.getDateDeliberation(), c.isResultatsPublies());
    }
}
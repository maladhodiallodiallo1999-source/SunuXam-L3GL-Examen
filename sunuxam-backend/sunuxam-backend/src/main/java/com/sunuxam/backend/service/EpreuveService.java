package com.sunuxam.backend.service;

import com.sunuxam.backend.dto.request.EpreuveRequest;
import com.sunuxam.backend.dto.response.EpreuveResponse;
import com.sunuxam.backend.model.Concours;
import com.sunuxam.backend.model.Epreuve;
import com.sunuxam.backend.repository.ConcoursRepository;
import com.sunuxam.backend.repository.EpreuveRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EpreuveService {

    private final EpreuveRepository epreuveRepository;
    private final ConcoursRepository concoursRepository;

    public List<EpreuveResponse> getByConcours(Long concoursId) {
        return epreuveRepository.findByConcoursId(concoursId).stream()
                .map(this::toResponse)
                .toList();
    }

    public EpreuveResponse create(Long concoursId, EpreuveRequest request) {
        Concours concours = concoursRepository.findById(concoursId)
                .orElseThrow(() -> new IllegalArgumentException("Concours introuvable avec l'id : " + concoursId));

        Epreuve epreuve = new Epreuve();
        applyRequest(epreuve, request);
        epreuve.setConcours(concours);
        epreuveRepository.save(epreuve);
        return toResponse(epreuve);
    }

    public EpreuveResponse update(Long id, EpreuveRequest request) {
        Epreuve epreuve = findByIdOrThrow(id);
        applyRequest(epreuve, request);
        epreuveRepository.save(epreuve);
        return toResponse(epreuve);
    }

    public void delete(Long id) {
        Epreuve epreuve = findByIdOrThrow(id);
        epreuveRepository.delete(epreuve);
    }

    private Epreuve findByIdOrThrow(Long id) {
        return epreuveRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Épreuve introuvable avec l'id : " + id));
    }

    private void applyRequest(Epreuve epreuve, EpreuveRequest request) {
        epreuve.setNom(request.getNom());
        epreuve.setCoefficient(request.getCoefficient());
        epreuve.setDureeMinutes(request.getDureeMinutes());
    }

    private EpreuveResponse toResponse(Epreuve e) {
        return new EpreuveResponse(e.getId(), e.getNom(), e.getCoefficient(),
                e.getDureeMinutes(), e.getConcours().getId());
    }
}
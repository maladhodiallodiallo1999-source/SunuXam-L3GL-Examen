package com.sunuxam.backend.service;

import com.sunuxam.backend.dto.response.CandidatureResponse;
import com.sunuxam.backend.model.Candidature;
import com.sunuxam.backend.model.Concours;
import com.sunuxam.backend.model.StatutCandidature;
import com.sunuxam.backend.model.User;
import com.sunuxam.backend.repository.CandidatureRepository;
import com.sunuxam.backend.repository.ConcoursRepository;
import com.sunuxam.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidatureService {

    private final CandidatureRepository candidatureRepository;
    private final ConcoursRepository concoursRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;

    public CandidatureResponse deposer(Long candidatId, Long concoursId,
                                       MultipartFile cv, MultipartFile photo, MultipartFile diplome) {

        if (candidatureRepository.findByCandidatIdAndConcoursId(candidatId, concoursId).isPresent()) {
            throw new IllegalArgumentException("Vous avez déjà déposé une candidature pour ce concours.");
        }

        User candidat = userRepository.findById(candidatId)
                .orElseThrow(() -> new IllegalArgumentException("Candidat introuvable."));
        Concours concours = concoursRepository.findById(concoursId)
                .orElseThrow(() -> new IllegalArgumentException("Concours introuvable."));

        Candidature candidature = new Candidature();
        candidature.setCandidat(candidat);
        candidature.setConcours(concours);
        candidature.setStatut(StatutCandidature.EN_ATTENTE);
        candidature.setCheminCv(fileStorageService.store(cv));
        candidature.setCheminPhoto(fileStorageService.store(photo));
        candidature.setCheminDiplome(fileStorageService.store(diplome));

        candidatureRepository.save(candidature);
        return toResponse(candidature);
    }

    public List<CandidatureResponse> getByCandidat(Long candidatId) {
        return candidatureRepository.findByCandidatId(candidatId).stream()
                .map(this::toResponse)
                .toList();
    }

    public List<CandidatureResponse> getByConcours(Long concoursId) {
        return candidatureRepository.findByConcoursId(concoursId).stream()
                .map(this::toResponse)
                .toList();
    }

    public CandidatureResponse changerStatut(Long id, StatutCandidature nouveauStatut) {
        Candidature candidature = findByIdOrThrow(id);
        candidature.setStatut(nouveauStatut);
        candidatureRepository.save(candidature);
        return toResponse(candidature);
    }

    private Candidature findByIdOrThrow(Long id) {
        return candidatureRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Candidature introuvable avec l'id : " + id));
    }

    private CandidatureResponse toResponse(Candidature c) {
        return new CandidatureResponse(
                c.getId(),
                c.getCandidat().getId(),
                c.getCandidat().getPrenom() + " " + c.getCandidat().getNom(),
                c.getConcours().getId(),
                c.getConcours().getTitre(),
                c.getStatut().name(),
                c.getResultat() != null ? c.getResultat().name() : null
        );
    }
}
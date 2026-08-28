package com.sunuxam.backend.repository;

import com.sunuxam.backend.model.Candidature;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CandidatureRepository extends JpaRepository<Candidature, Long> {
    List<Candidature> findByConcoursId(Long concoursId);
    List<Candidature> findByCandidatId(Long candidatId);
    Optional<Candidature> findByCandidatIdAndConcoursId(Long candidatId, Long concoursId);
}
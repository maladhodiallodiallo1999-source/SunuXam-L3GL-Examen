package com.sunuxam.backend.repository;

import com.sunuxam.backend.model.Epreuve;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EpreuveRepository extends JpaRepository<Epreuve, Long> {
    List<Epreuve> findByConcoursId(Long concoursId);
}
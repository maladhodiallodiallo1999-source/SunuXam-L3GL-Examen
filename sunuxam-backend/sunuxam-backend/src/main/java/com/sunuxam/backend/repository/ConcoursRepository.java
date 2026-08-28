package com.sunuxam.backend.repository;

import com.sunuxam.backend.model.Concours;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConcoursRepository extends JpaRepository<Concours, Long> {
}
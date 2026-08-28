package com.sunuxam.backend.repository;

import com.sunuxam.backend.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByCandidatureId(Long candidatureId);
}
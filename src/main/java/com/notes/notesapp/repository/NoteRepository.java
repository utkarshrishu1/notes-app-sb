package com.notes.notesapp.repository;

import com.notes.notesapp.entity.Note;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface NoteRepository extends CrudRepository<Note, Long> {
    Optional<Note> findByTitleAndUserId(String title, Long id);
    Page<Note> findByUserId(Long id, Pageable pageable);
}

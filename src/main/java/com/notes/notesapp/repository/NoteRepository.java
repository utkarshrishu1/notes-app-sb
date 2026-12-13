package com.notes.notesapp.repository;

import com.notes.notesapp.entity.Note;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface NoteRepository extends CrudRepository<Note, Long> {
    Optional<Note> findByTitleAndUserId(String title, Long id);
    Iterable<Note> findByUserId(Long id);
}

package com.notes.notesapp.service;

import com.notes.notesapp.dto.NoteDTO;
import com.notes.notesapp.dto.NoteRequestDTO;
import com.notes.notesapp.exception.ResourceAlreadyExistException;
import com.notes.notesapp.exception.ResourceNotFoundException;
import com.notes.notesapp.exception.UserAuthException;
import org.aspectj.weaver.ast.Not;

import java.util.List;

public interface NoteService {
    public NoteDTO createNote(NoteRequestDTO note) throws ResourceAlreadyExistException;
    public List<NoteDTO> getAllNotes();
    public NoteDTO getNote(Long id) throws ResourceNotFoundException, UserAuthException;
    public NoteDTO updateNote(Long id, NoteRequestDTO noteDTO) throws ResourceNotFoundException, ResourceAlreadyExistException, UserAuthException;
    public NoteDTO deleteNote(Long id) throws ResourceNotFoundException, UserAuthException;
}

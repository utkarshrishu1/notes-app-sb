package com.notes.notesapp.controller;

import com.notes.notesapp.dto.NoteDTO;
import com.notes.notesapp.dto.NoteRequestDTO;
import com.notes.notesapp.entity.Note;
import com.notes.notesapp.exception.ResourceAlreadyExistException;
import com.notes.notesapp.exception.ResourceNotFoundException;
import com.notes.notesapp.exception.UserAuthException;
import com.notes.notesapp.service.NoteService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {

    @Autowired
    NoteService noteService;

    @PostMapping("/note")
    public ResponseEntity<NoteDTO> createNote(@Valid @RequestBody NoteRequestDTO noteDTO) throws ResourceAlreadyExistException {
        return new ResponseEntity<>(noteService.createNote(noteDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<NoteDTO>> getAllNotes(@RequestParam int page, @RequestParam int size) {
        return new ResponseEntity<>(noteService.getAllNotes(page, size), HttpStatus.OK);
    }

    @GetMapping("/note/{id}")
    public ResponseEntity<NoteDTO> getNote(@PathVariable Long id) throws ResourceNotFoundException, UserAuthException {
        return new ResponseEntity<>(noteService.getNote(id), HttpStatus.OK);
    }

    @PutMapping("/note/{id}")
    public ResponseEntity<NoteDTO> updateNote(@PathVariable Long id, @RequestBody NoteRequestDTO noteDTO) throws ResourceNotFoundException, ResourceAlreadyExistException, UserAuthException
    {
        return new ResponseEntity<>(noteService.updateNote(id, noteDTO), HttpStatus.OK);
    }
    @DeleteMapping("/note/{id}")
    public ResponseEntity<NoteDTO> deleteNote(@PathVariable Long id) throws ResourceNotFoundException, UserAuthException
    {
        return new ResponseEntity<>(noteService.deleteNote(id), HttpStatus.OK);
    }
}

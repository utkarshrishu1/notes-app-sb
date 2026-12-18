package com.notes.notesapp.service.impl;

import com.notes.notesapp.dto.NoteDTO;
import com.notes.notesapp.dto.NoteRequestDTO;
import com.notes.notesapp.entity.CustomUserDetails;
import com.notes.notesapp.entity.Note;
import com.notes.notesapp.entity.User;
import com.notes.notesapp.exception.ResourceAlreadyExistException;
import com.notes.notesapp.exception.ResourceNotFoundException;
import com.notes.notesapp.exception.UserAuthException;
import com.notes.notesapp.mapper.NoteMapper;
import com.notes.notesapp.repository.NoteRepository;
import com.notes.notesapp.service.NoteService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class NoteServiceImpl implements NoteService {

    @Autowired
    NoteRepository noteRepository;

    @Override
    public NoteDTO createNote(NoteRequestDTO note) throws ResourceAlreadyExistException{

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = customUserDetails.getUser();

        Optional<Note> noteByTitle = noteRepository.findByTitleAndUserId(note.getTitle(), user.getId());
        if(noteByTitle.isPresent())
            throw new ResourceAlreadyExistException("Note by title: `"+note.getTitle()+"` already Exist!");
        Note createdNote = noteRepository.save(new Note(note.getTitle(), note.getNote(), user));
        return NoteMapper.toDTO(createdNote);
    }

    @Override
    public Page<NoteDTO> getAllNotes(int page, int size) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = customUserDetails.getUser();

        Pageable pageable = PageRequest.of(page, size);
        Page<Note> notes = noteRepository.findByUserId(user.getId(), pageable);
        return notes.map(NoteMapper::toDTO);
    }

    @Override
    public NoteDTO getNote(Long id) throws ResourceNotFoundException, UserAuthException{
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = customUserDetails.getUser();

        Optional<Note> optional = noteRepository.findById(id);
        Note note = optional.orElseThrow(()-> new ResourceNotFoundException("Note with id: "+id+" do not exist!"));
        if(note.getUser().getId() != user.getId())
            throw new UserAuthException("Access Denied!");
        return NoteMapper.toDTO(note);
    }

    @Override
    public NoteDTO updateNote(Long id, NoteRequestDTO noteDTO) throws ResourceNotFoundException, ResourceAlreadyExistException, UserAuthException
    {
        if(id == null)
        {
            throw new ResourceNotFoundException("Note id not provided!");
        }
        Optional<Note> optional = noteRepository.findById(id);
        Note note = optional.orElseThrow(()-> new ResourceNotFoundException("Note with id: "+noteDTO.getNote()+ "not found! Please provide correct note id"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = customUserDetails.getUser();

        if(note.getUser().getId() != user.getId())
            throw new UserAuthException("Access Denied");

        if(!note.getTitle().equals(noteDTO.getTitle()))
        {
            Optional<Note> noteByTitle = noteRepository.findByTitleAndUserId(noteDTO.getTitle(), user.getId());
            if(noteByTitle.isPresent())
                throw new ResourceAlreadyExistException("A note with title `"+noteDTO.getTitle()+"` already Exists!");
        }
        note.setNote(noteDTO.getNote());
        note.setTitle(noteDTO.getTitle());
        noteRepository.save(note);
        return NoteMapper.toDTO(note);
    }
    @Override
    public NoteDTO deleteNote(Long id) throws ResourceNotFoundException, UserAuthException
    {
        Optional<Note> optional = noteRepository.findById(id);
        Note note = optional.orElseThrow(()-> new ResourceNotFoundException("Note with id: "+id+" not found!"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = customUserDetails.getUser();

        if(note.getUser().getId() != user.getId())
            throw new UserAuthException("Access Denied!");
        noteRepository.delete(note);
        return NoteMapper.toDTO(note);
    }
}

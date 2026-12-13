package com.notes.notesapp.mapper;

import com.notes.notesapp.dto.NoteDTO;
import com.notes.notesapp.entity.Note;

public class NoteMapper {
    public static Note toEntity(NoteDTO dto)
    {
        Note note = new Note();
        note.setId(dto.getId());
        note.setNote(dto.getNote());
        note.setTitle(dto.getTitle());
        return note;
    }
    public static NoteDTO toDTO(Note note)
    {
        NoteDTO dto = new NoteDTO();
        dto.setId(note.getId());
        dto.setNote(note.getNote());
        dto.setTitle(note.getTitle());
        return dto;
    }
}

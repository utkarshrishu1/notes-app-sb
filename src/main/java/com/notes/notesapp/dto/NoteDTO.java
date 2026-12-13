package com.notes.notesapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class NoteDTO {
    private Long id;
    private String note;
    private String title;
}

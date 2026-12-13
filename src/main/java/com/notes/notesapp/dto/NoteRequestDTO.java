package com.notes.notesapp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NoteRequestDTO {
    @NotBlank(message = "Note Title can not be Empty!")
    private String title;
    @NotBlank(message = "Note can note be Emtpy!")
    private String note;
}

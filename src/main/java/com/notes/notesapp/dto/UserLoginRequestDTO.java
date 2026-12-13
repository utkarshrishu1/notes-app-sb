package com.notes.notesapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserLoginRequestDTO {

    @Email(message = "Invalid Email!")
    @NotBlank(message = "Email can not blank!")
    private String email;

    @NotBlank(message = "Password can not be blank!")
    private String password;
}
package com.notes.notesapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDTO {
    private Long id;

    @Email(message = "Invalid Email!")
    @NotBlank(message = "Email can not be Blank!")
    private String email;

    @Size(min = 5, max = 20, message = "Username should be between 5 to 20 Characters")
    @NotBlank(message = "Username can not be Blank!")
    private String username;

    @Size(min = 5, max = 20, message = "Password should be between 5 to 20 Characters")
    @NotBlank(message = "Password is required")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).*$", message = "Password must contain between a uppercase, lowercase, digit.")
    private String password;
}

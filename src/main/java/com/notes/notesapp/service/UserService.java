package com.notes.notesapp.service;

import com.notes.notesapp.dto.UserLoginRequestDTO;
import com.notes.notesapp.dto.UserResponseDTO;
import com.notes.notesapp.dto.UserDTO;
import com.notes.notesapp.exception.ResourceAlreadyExistException;
import com.notes.notesapp.exception.ResourceNotFoundException;
import com.notes.notesapp.exception.UserAuthException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface UserService {
    public UserResponseDTO createUser(UserDTO userDTO) throws ResourceAlreadyExistException;
    public UserResponseDTO loginUser(UserLoginRequestDTO userDTO, HttpServletRequest request, HttpServletResponse response) throws ResourceNotFoundException, UserAuthException;
}
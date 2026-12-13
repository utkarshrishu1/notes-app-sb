package com.notes.notesapp.controller;

import com.notes.notesapp.dto.UserLoginRequestDTO;
import com.notes.notesapp.dto.UserResponseDTO;
import com.notes.notesapp.dto.UserDTO;
import com.notes.notesapp.exception.ResourceAlreadyExistException;
import com.notes.notesapp.exception.ResourceNotFoundException;
import com.notes.notesapp.exception.UserAuthException;
import com.notes.notesapp.service.UserService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController{

    @Autowired
    UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserDTO userDTO) throws ResourceAlreadyExistException
    {
        return new ResponseEntity<>(userService.createUser(userDTO), HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> loginUser(@Valid @RequestBody UserLoginRequestDTO userDTO,
                                                     HttpServletRequest request, HttpServletResponse response) throws ResourceNotFoundException, UserAuthException
    {
        return new ResponseEntity<>(userService.loginUser(userDTO, request, response), HttpStatus.OK);
    }
}

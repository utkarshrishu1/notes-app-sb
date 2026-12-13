package com.notes.notesapp.service.impl;

import com.notes.notesapp.dto.UserLoginRequestDTO;
import com.notes.notesapp.dto.UserResponseDTO;
import com.notes.notesapp.dto.UserDTO;
import com.notes.notesapp.entity.User;
import com.notes.notesapp.exception.ResourceAlreadyExistException;
import com.notes.notesapp.exception.ResourceNotFoundException;
import com.notes.notesapp.exception.UserAuthException;
import com.notes.notesapp.mapper.UserMapper;
import com.notes.notesapp.repository.UserRepository;
import com.notes.notesapp.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    SecurityContextRepository securityContextRepository;

    @Override
    public UserResponseDTO createUser(UserDTO userDTO) throws ResourceAlreadyExistException
    {
        Optional<User> userByEmail =  userRepository.findByEmail(userDTO.getEmail());
        if(userByEmail.isPresent())
        {
            throw new ResourceAlreadyExistException("User with email "+userDTO.getEmail()+" already Exist!");
        }
        Optional<User> userByUsername = userRepository.findByUsername(userDTO.getUsername());
        if(userByUsername.isPresent())
        {
            throw new ResourceAlreadyExistException("User with username "+userDTO.getUsername()+" already Exist!");
        }
        User user = new User();
        user.setEmail(userDTO.getEmail());
        user.setUsername(userDTO.getUsername());
        String encodedPassword = passwordEncoder.encode(userDTO.getPassword());
        user.setPassword(encodedPassword);
        User createdUser = userRepository.save(user);
        return UserMapper.toUserResponseDTO(createdUser);
    }
    @Override
    public UserResponseDTO loginUser(UserLoginRequestDTO userDTO,
                                     HttpServletRequest request, HttpServletResponse response)
            throws ResourceNotFoundException, UserAuthException
    {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                userDTO.getEmail(),
                                userDTO.getPassword()
                        )
                );

        SecurityContext context =
                SecurityContextHolder.createEmptyContext();

        context.setAuthentication(authentication);

        SecurityContextHolder.setContext(context);

        securityContextRepository.saveContext(
                context,
                request,
                response
        );

        User user = userRepository.findByEmail(userDTO.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
        return UserMapper.toUserResponseDTO(user);
    }
}

package com.notes.notesapp.mapper;

import com.notes.notesapp.dto.UserResponseDTO;
import com.notes.notesapp.dto.UserDTO;
import com.notes.notesapp.entity.User;

public class UserMapper {

    public static UserDTO toDTO(User user)
    {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setEmail(user.getEmail());
        userDTO.setUsername(user.getUsername());
        return userDTO;
    }
    public static  User toEntity(UserDTO userDTO)
    {
        User user = new User();
        user.setId(userDTO.getId());
        user.setEmail(userDTO.getEmail());
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        return user;
    }
    public static UserResponseDTO toUserResponseDTO(User user)
    {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        return dto;
    }
}

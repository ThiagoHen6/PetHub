package com.example.pethub.mapper;

import com.example.pethub.dto.UserRequestDTO;
import com.example.pethub.dto.UserResponseDTO;
import com.example.pethub.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserRequestDTO dto) {
        User u = new User();
        u.setUsername(dto.getUsername());
        u.setEmail(dto.getEmail());
        u.setPassword(dto.getPassword());
        return u;
    }

    public UserResponseDTO toResponse(User u) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setUsername(u.getUsername());
        dto.setId(u.getId());
        return dto;
    }
}

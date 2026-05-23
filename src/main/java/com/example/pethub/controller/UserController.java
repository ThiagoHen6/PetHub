package com.example.pethub.controller;

import com.example.pethub.dto.UserRequestDTO;
import com.example.pethub.dto.UserResponseDTO;
import com.example.pethub.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/usuarios")
public class UserController {
    private final UserService userService;

    @PostMapping("/cadastrar")
    public ResponseEntity<UserResponseDTO> cadastrar(@Valid @RequestBody UserRequestDTO dto) {
        UserResponseDTO userSalvo = userService.cadastrarUsuario(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(userSalvo);
    }
}

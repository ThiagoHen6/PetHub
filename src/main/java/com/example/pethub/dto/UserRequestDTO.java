package com.example.pethub.dto;

import com.example.pethub.model.Pet;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class UserRequestDTO {
    @NotBlank(message = "O nome de usuário é obrigatório")
    private String username;
    @Email(message = "O email deve ser válido")
    private String email;
    @NotBlank(message = "A senha é obrigatório")
    private String password;
}

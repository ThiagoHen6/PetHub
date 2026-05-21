package com.example.pethub.dto;

import com.example.pethub.model.PetType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PetRequestDTO {
    @NotBlank(message = "O Pet precisa de um nome")
    private String petName;
    private String description;
    @Positive(message = "A idade do pet deve ser um número positivo")
    private int age;
    @NotBlank(message = "O Pet precisa de uma raça")
    private String race;
    @NotNull(message = "O tipo do pet é obrigatório")
    private PetType petType;
}

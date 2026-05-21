package com.example.pethub.dto;

import com.example.pethub.model.PetType;
import lombok.Data;

@Data
public class PetResponseDTO {
    private Long id;
    private String petName;
    private String description;
    private int age;
    private String race;
    private Long userId;
    private PetType petType;
}

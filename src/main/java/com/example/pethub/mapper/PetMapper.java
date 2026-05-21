package com.example.pethub.mapper;

import com.example.pethub.dto.PetRequestDTO;
import com.example.pethub.dto.PetResponseDTO;
import com.example.pethub.model.Pet;
import org.springframework.stereotype.Component;

@Component
public class PetMapper {
    public Pet toEntity(PetRequestDTO dto) {
        Pet p = new Pet();
        p.setAge(dto.getAge());
        p.setPetName(dto.getPetName());
        p.setPetType(dto.getPetType());
        p.setRace(dto.getRace());
        p.setDescription(dto.getDescription());
        return p;
    }
    public PetResponseDTO toResponse(Pet p) {
        PetResponseDTO dto = new PetResponseDTO();
        dto.setAge(p.getAge());
        dto.setPetName(p.getPetName());
        dto.setPetType(p.getPetType());
        dto.setRace(p.getRace());
        dto.setUserId(p.getUser().getId());
        dto.setDescription(p.getDescription());
        dto.setId(p.getId());
        return dto;
    }
}

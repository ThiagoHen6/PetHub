package com.example.pethub.service;

import com.example.pethub.dto.PetRequestDTO;
import com.example.pethub.dto.PetResponseDTO;
import com.example.pethub.mapper.PetMapper;
import com.example.pethub.model.Pet;
import com.example.pethub.model.User;
import com.example.pethub.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PetService {
    private final PetRepository petRepository;
    private final PetMapper petMapper;

    public Page<PetResponseDTO> listarPets(Long userId, int pagina, int tamanho) {
        Pageable pageable = PageRequest.of(pagina, tamanho, Sort.by("petName"));
        Page<Pet> pets = petRepository.findByUserId(userId, pageable);
        return pets.map(petMapper::toResponse);
    }

    public PetResponseDTO cadastrarPet(PetRequestDTO dto, User user) {
        Pet p = petMapper.toEntity(dto);
        p.setUser(user);
        Pet petSalvo = petRepository.save(p);
        return petMapper.toResponse(petSalvo);
    }

    public PetResponseDTO atualizarPet(Long petId ,PetRequestDTO dto, User user) {
        Pet petEx = petRepository.findById(petId)
                .orElseThrow(() -> new RuntimeException("Pet não encontrado"));

        if (!petEx.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Esse pet não é seu");
        }

        petEx.setPetName(dto.getPetName());
        petEx.setDescription(dto.getDescription());
        petEx.setAge(dto.getAge());
        petEx.setRace(dto.getRace());
        petEx.setPetType(dto.getPetType());
        return petMapper.toResponse(petRepository.save(petEx));
    }

    public void deletarPet(Long petId, User user) {
        Pet petEx = petRepository.findById(petId)
                .orElseThrow(() -> new RuntimeException("Pet não encontrado"));

        if (!petEx.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Esse pet não é seu");
        }

        petRepository.delete(petEx);
    }


}

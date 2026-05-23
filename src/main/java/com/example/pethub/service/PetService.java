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

    public PetResponseDTO cadastrarPet(User user, PetRequestDTO dto) {
        Pet pet = petMapper.toEntity(dto);
        pet.setUser(user);
        Pet petSalvo = petRepository.save(pet);
        return petMapper.toResponse(petSalvo);
    }

    public PetResponseDTO atualizarPet(User user, PetRequestDTO dto, Long petId) {
        Pet petEx = petRepository.findById(petId)
                .orElseThrow(() -> new RuntimeException("Pet não encontrado"));
        if (!petEx.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Este pet não lhe pertence");
        }

        petEx.setPetType(dto.getPetType());
        petEx.setPetName(dto.getPetName());
        petEx.setDescription(dto.getDescription());
        petEx.setAge(dto.getAge());
        petEx.setRace(dto.getRace());
        Pet petSalvo = petRepository.save(petEx);
        return petMapper.toResponse(petSalvo);
    }

    public void deletarPet(User user, Long petId) {
        Pet petEx = petRepository.findById(petId)
                .orElseThrow(() -> new RuntimeException("Pet não encontrado"));
        if (!petEx.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Este pet não lhe pertence");
        }

        petRepository.delete(petEx);
    }

}

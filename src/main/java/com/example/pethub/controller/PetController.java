package com.example.pethub.controller;

import com.example.pethub.dto.PetRequestDTO;
import com.example.pethub.dto.PetResponseDTO;
import com.example.pethub.model.User;
import com.example.pethub.service.PetService;
import com.example.pethub.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pets")
@RequiredArgsConstructor
public class PetController {
    private final PetService petService;
    private final UserService userService;

    public User getUsuarioLogado() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return (User) userService.loadUserByUsername(username);
    }

    @GetMapping
    public ResponseEntity<Page<PetResponseDTO>> listar(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanho
    ) {
        User user = getUsuarioLogado();
        Page<PetResponseDTO> pets = petService.listarPets(user.getId(), pagina, tamanho);
        return ResponseEntity.ok(pets);
    }

    @PostMapping
    public ResponseEntity<PetResponseDTO> cadastrar(@Valid @RequestBody PetRequestDTO dto) {
        User user = getUsuarioLogado();
        PetResponseDTO petSalvo = petService.cadastrarPet(user, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(petSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetResponseDTO> atualizar(@Valid @RequestBody PetRequestDTO dto, @PathVariable Long id) {
        User user = getUsuarioLogado();
        PetResponseDTO petAtualizado = petService.atualizarPet(user, dto, id);
        return ResponseEntity.ok(petAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        User user = getUsuarioLogado();
        petService.deletarPet(user, id);
        return ResponseEntity.noContent().build();
    }
}

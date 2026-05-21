package com.example.pethub.repository;

import com.example.pethub.model.Pet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {
    Page<Pet> findByUserId(Long userId, Pageable pageable);
}

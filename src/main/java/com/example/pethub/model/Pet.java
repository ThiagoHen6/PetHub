package com.example.pethub.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private String petName;
    private int age;
    private String race;
    @Enumerated(EnumType.STRING)
    private PetType petType;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Pet() {}

    public Pet(String description, String petName, int age, PetType petType, User user, String race) {
        this.description = description;
        this.petName = petName;
        this.age = age;
        this.petType = petType;
        this.user = user;
        this.race = race;
    }
}

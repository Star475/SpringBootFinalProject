package com.example.petadoptionsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

/**
 * Adopter Entity - Represents a potential pet adopter
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Entity
@Table(name = "adopter")
@Data
public class Adopter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(name = "email", nullable = false, length = 100, unique = true)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "state", length = 50)
    private String state;

    @Column(name = "zip_code", length = 10)
    private String zipCode;

    @Column(name = "preferred_pet_types", length = 200)
    private String preferredPetTypes;

    @Column(name = "experience_level", length = 50)
    @Enumerated(EnumType.STRING)
    private ExperienceLevel experienceLevel;

    @Column(name = "has_yard")
    private Boolean hasYard;

    @Column(name = "other_pets")
    private Boolean otherPets;

    @Column(name = "children")
    private Boolean children;

    @OneToMany(mappedBy = "adopter", cascade = CascadeType.ALL, orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<AdoptionApplication> adoptionApplications = new HashSet<>();

    public enum ExperienceLevel {
        NONE, BEGINNER, INTERMEDIATE, EXPERIENCED, EXPERT
    }
}

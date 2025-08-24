package com.example.petadoptionsystem.controller.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.petadoptionsystem.entity.Pet;
import com.example.petadoptionsystem.entity.AdoptionApplication;

import java.util.HashSet;
import java.util.Set;

/**
 * Data Transfer Object for Pet entity
 * 
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
public class PetData {

    private Long id;
    private String name;
    private String breed;
    private Integer age;
    private Pet.Gender gender;
    private Pet.HealthStatus healthStatus;
    private Pet.AvailabilityStatus availabilityStatus;
    private String description;
    private Double weight;
    private String color;
    private Long petShelterId;
    
    // Relationships - will be populated when needed
    private Set<AdoptionApplicationData> adoptionApplications = new HashSet<>();

    public PetData(Pet pet) {
        this.id = pet.getId();
        this.name = pet.getName();
        this.breed = pet.getBreed();
        this.age = pet.getAge();
        this.gender = pet.getGender();
        this.healthStatus = pet.getHealthStatus();
        this.availabilityStatus = pet.getAvailabilityStatus();
        this.description = pet.getDescription();
        this.weight = pet.getWeight();
        this.color = pet.getColor();
        
        if (pet.getPetShelter() != null) {
            this.petShelterId = pet.getPetShelter().getId();
        }

        // Convert related entities to DTOs
        for (AdoptionApplication application : pet.getAdoptionApplications()) {
            this.adoptionApplications.add(new AdoptionApplicationData(application));
        }
    }
}

package com.example.petadoptionsystem.controller.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.petadoptionsystem.entity.Adopter;
import com.example.petadoptionsystem.entity.AdoptionApplication;

import java.util.HashSet;
import java.util.Set;

/**
 * Data Transfer Object for Adopter entity
 * 
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
public class AdopterData {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String preferredPetTypes;
    private Adopter.ExperienceLevel experienceLevel;
    private Boolean hasYard;
    private Boolean otherPets;
    private Boolean children;
    
    // Relationships - will be populated when needed
    private Set<AdoptionApplicationData> adoptionApplications = new HashSet<>();

    public AdopterData(Adopter adopter) {
        this.id = adopter.getId();
        this.firstName = adopter.getFirstName();
        this.lastName = adopter.getLastName();
        this.email = adopter.getEmail();
        this.phone = adopter.getPhone();
        this.address = adopter.getAddress();
        this.city = adopter.getCity();
        this.state = adopter.getState();
        this.zipCode = adopter.getZipCode();
        this.preferredPetTypes = adopter.getPreferredPetTypes();
        this.experienceLevel = adopter.getExperienceLevel();
        this.hasYard = adopter.getHasYard();
        this.otherPets = adopter.getOtherPets();
        this.children = adopter.getChildren();

        // Convert related entities to DTOs
        for (AdoptionApplication application : adopter.getAdoptionApplications()) {
            this.adoptionApplications.add(new AdoptionApplicationData(application));
        }
    }
}

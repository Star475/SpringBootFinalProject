package com.example.petadoptionsystem.controller.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.petadoptionsystem.entity.PetShelter;
import com.example.petadoptionsystem.entity.Pet;
import com.example.petadoptionsystem.entity.StaffMember;
import com.example.petadoptionsystem.entity.AdoptionApplication;

import java.util.HashSet;
import java.util.Set;

/**
 * Data Transfer Object for PetShelter entity
 * 
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
public class PetShelterData {

    private Long id;
    private String name;
    private String address;
    private String phone;
    private String email;
    private Integer capacity;
    private String description;
    
    // Relationships - will be populated when needed
    private Set<PetData> pets = new HashSet<>();
    private Set<StaffMemberData> staffMembers = new HashSet<>();
    private Set<AdoptionApplicationData> adoptionApplications = new HashSet<>();

    public PetShelterData(PetShelter petShelter) {
        this.id = petShelter.getId();
        this.name = petShelter.getName();
        this.address = petShelter.getAddress();
        this.phone = petShelter.getPhone();
        this.email = petShelter.getEmail();
        this.capacity = petShelter.getCapacity();
        this.description = petShelter.getDescription();

        // Convert related entities to DTOs
        for (Pet pet : petShelter.getPets()) {
            this.pets.add(new PetData(pet));
        }

        for (StaffMember staffMember : petShelter.getStaffMembers()) {
            this.staffMembers.add(new StaffMemberData(staffMember));
        }

        for (AdoptionApplication application : petShelter.getAdoptionApplications()) {
            this.adoptionApplications.add(new AdoptionApplicationData(application));
        }
    }
}

package com.example.petadoptionsystem.controller.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.petadoptionsystem.entity.StaffMember;
import com.example.petadoptionsystem.entity.AdoptionApplication;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * Data Transfer Object for StaffMember entity
 * 
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
public class StaffMemberData {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private StaffMember.Role role;
    private LocalDate hireDate;
    private Boolean isActive;
    private String specialization;
    private Long petShelterId;
    
    // Relationships - will be populated when needed
    private Set<AdoptionApplicationData> adoptionApplications = new HashSet<>();

    public StaffMemberData(StaffMember staffMember) {
        this.id = staffMember.getId();
        this.firstName = staffMember.getFirstName();
        this.lastName = staffMember.getLastName();
        this.email = staffMember.getEmail();
        this.phone = staffMember.getPhone();
        this.role = staffMember.getRole();
        this.hireDate = staffMember.getHireDate();
        this.isActive = staffMember.getIsActive();
        this.specialization = staffMember.getSpecialization();
        
        if (staffMember.getPetShelter() != null) {
            this.petShelterId = staffMember.getPetShelter().getId();
        }

        // Convert related entities to DTOs
        for (AdoptionApplication application : staffMember.getAdoptionApplications()) {
            this.adoptionApplications.add(new AdoptionApplicationData(application));
        }
    }
}

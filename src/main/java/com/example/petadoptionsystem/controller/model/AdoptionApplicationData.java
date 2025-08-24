package com.example.petadoptionsystem.controller.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.petadoptionsystem.entity.AdoptionApplication;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for AdoptionApplication entity
 * 
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor
public class AdoptionApplicationData {

    private Long id;
    private LocalDateTime applicationDate;
    private AdoptionApplication.ApplicationStatus status;
    private String notes;
    private LocalDateTime decisionDate;
    private String decisionNotes;
    private Long petId;
    private Long adopterId;
    private Long staffMemberId;
    private Long petShelterId;

    public AdoptionApplicationData(AdoptionApplication application) {
        this.id = application.getId();
        this.applicationDate = application.getApplicationDate();
        this.status = application.getStatus();
        this.notes = application.getNotes();
        this.decisionDate = application.getDecisionDate();
        this.decisionNotes = application.getDecisionNotes();
        
        if (application.getPet() != null) {
            this.petId = application.getPet().getId();
        }
        
        if (application.getAdopter() != null) {
            this.adopterId = application.getAdopter().getId();
        }
        
        if (application.getStaffMember() != null) {
            this.staffMemberId = application.getStaffMember().getId();
        }
        
        if (application.getPetShelter() != null) {
            this.petShelterId = application.getPetShelter().getId();
        }
    }
}

package com.example.petadoptionsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * Adoption Application Entity - Manages the many-to-many relationship between Pet and Adopter
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Entity
@Table(name = "adoption_application")
@Data
public class AdoptionApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "application_date", nullable = false)
    private LocalDateTime applicationDate;

    @Column(name = "status", nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    @Column(name = "notes", length = 1000)
    private String notes;

    @Column(name = "decision_date")
    private LocalDateTime decisionDate;

    @Column(name = "decision_notes", length = 500)
    private String decisionNotes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_id", nullable = false)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Pet pet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "adopter_id", nullable = false)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Adopter adopter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "staff_member_id")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private StaffMember staffMember;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_shelter_id", nullable = false)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private PetShelter petShelter;

    public enum ApplicationStatus {
        PENDING, UNDER_REVIEW, APPROVED, REJECTED, COMPLETED, CANCELLED
    }
}

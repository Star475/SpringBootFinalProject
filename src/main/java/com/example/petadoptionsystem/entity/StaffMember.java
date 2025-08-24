package com.example.petadoptionsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * Staff Member Entity - Represents staff members working at pet shelters
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Entity
@Table(name = "staff_member")
@Data
public class StaffMember {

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

    @Column(name = "role", nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(name = "hire_date", nullable = false)
    private LocalDate hireDate;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "specialization", length = 200)
    private String specialization;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_shelter_id", nullable = false)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private PetShelter petShelter;

    @OneToMany(mappedBy = "staffMember", cascade = CascadeType.ALL, orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<AdoptionApplication> adoptionApplications = new HashSet<>();

    public enum Role {
        ADMIN, CASE_WORKER, VET_TECH, VOLUNTEER, MANAGER, RECEPTIONIST
    }
}

package com.example.petadoptionsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

/**
 * Pet Entity - Represents a pet available for adoption
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Entity
@Table(name = "pet")
@Data
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "breed", length = 100)
    private String breed;

    @Column(name = "age")
    private Integer age;

    @Column(name = "gender", length = 10)
    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name = "health_status", length = 50)
    @Enumerated(EnumType.STRING)
    private HealthStatus healthStatus;

    @Column(name = "availability_status", length = 50)
    @Enumerated(EnumType.STRING)
    private AvailabilityStatus availabilityStatus;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "weight")
    private Double weight;

    @Column(name = "color", length = 50)
    private String color;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_shelter_id", nullable = false)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private PetShelter petShelter;

    @OneToMany(mappedBy = "pet", cascade = CascadeType.ALL, orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<AdoptionApplication> adoptionApplications = new HashSet<>();

    public enum Gender {
        MALE, FEMALE, UNKNOWN
    }

    public enum HealthStatus {
        HEALTHY, MINOR_ISSUES, MAJOR_ISSUES, UNDER_TREATMENT, RECOVERING
    }

    public enum AvailabilityStatus {
        AVAILABLE, PENDING_ADOPTION, ADOPTED, UNAVAILABLE
    }
}

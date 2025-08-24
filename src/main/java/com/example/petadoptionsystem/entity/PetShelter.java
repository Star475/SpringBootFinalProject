package com.example.petadoptionsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

/**
 * Pet Shelter Entity - Represents a pet shelter or rescue organization
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Entity
@Table(name = "pet_shelter")
@Data
public class PetShelter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "address", nullable = false, length = 255)
    private String address;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "description", length = 500)
    private String description;

    @OneToMany(mappedBy = "petShelter", cascade = CascadeType.ALL, orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Pet> pets = new HashSet<>();

    @OneToMany(mappedBy = "petShelter", cascade = CascadeType.ALL, orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<StaffMember> staffMembers = new HashSet<>();

    @OneToMany(mappedBy = "petShelter", cascade = CascadeType.ALL, orphanRemoval = true)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<AdoptionApplication> adoptionApplications = new HashSet<>();
}

package com.example.petadoptionsystem.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.petadoptionsystem.entity.Pet;
import com.example.petadoptionsystem.entity.Pet.AvailabilityStatus;

import java.util.List;

/**
 * Data Access Object for Pet entity
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Repository
public interface PetDao extends JpaRepository<Pet, Long> {
    
    // Find pets by availability status
    List<Pet> findByAvailabilityStatus(AvailabilityStatus status);
    
    // Find pets by shelter ID
    List<Pet> findByPetShelterId(Long shelterId);
    
    // Find pets by breed
    List<Pet> findByBreedContainingIgnoreCase(String breed);
    
    // Find available pets by shelter ID
    List<Pet> findByPetShelterIdAndAvailabilityStatus(Long shelterId, AvailabilityStatus status);
}

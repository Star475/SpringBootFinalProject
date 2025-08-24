package com.example.petadoptionsystem.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.petadoptionsystem.entity.PetShelter;

/**
 * Data Access Object for PetShelter entity
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Repository
public interface PetShelterDao extends JpaRepository<PetShelter, Long> {
    
    // Custom query methods can be added here if needed
    // For example:
    // List<PetShelter> findByNameContainingIgnoreCase(String name);
    // List<PetShelter> findByCapacityGreaterThan(Integer capacity);
}

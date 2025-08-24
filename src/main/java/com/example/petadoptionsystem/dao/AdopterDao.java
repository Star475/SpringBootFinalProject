package com.example.petadoptionsystem.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.petadoptionsystem.entity.Adopter;

import java.util.Optional;
import java.util.List;

/**
 * Data Access Object for Adopter entity
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Repository
public interface AdopterDao extends JpaRepository<Adopter, Long> {
    
    // Find adopter by email
    Optional<Adopter> findByEmail(String email);
    
    // Find adopters by last name
    List<Adopter> findByLastNameContainingIgnoreCase(String lastName);
    
    // Find adopters by experience level
    List<Adopter> findByExperienceLevel(Adopter.ExperienceLevel experienceLevel);
}

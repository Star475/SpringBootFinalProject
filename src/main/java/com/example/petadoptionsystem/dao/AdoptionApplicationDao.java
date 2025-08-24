package com.example.petadoptionsystem.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.petadoptionsystem.entity.AdoptionApplication;
import com.example.petadoptionsystem.entity.AdoptionApplication.ApplicationStatus;

import java.util.List;

/**
 * Data Access Object for AdoptionApplication entity
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Repository
public interface AdoptionApplicationDao extends JpaRepository<AdoptionApplication, Long> {
    
    // Find applications by status
    List<AdoptionApplication> findByStatus(ApplicationStatus status);
    
    // Find applications by pet ID
    List<AdoptionApplication> findByPetId(Long petId);
    
    // Find applications by adopter ID
    List<AdoptionApplication> findByAdopterId(Long adopterId);
    
    // Find applications by shelter ID
    List<AdoptionApplication> findByPetShelterId(Long shelterId);
    
    // Find applications by staff member ID
    List<AdoptionApplication> findByStaffMemberId(Long staffMemberId);
    
    // Find applications by pet ID and status
    List<AdoptionApplication> findByPetIdAndStatus(Long petId, ApplicationStatus status);
}

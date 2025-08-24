package com.example.petadoptionsystem.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.petadoptionsystem.entity.StaffMember;

import java.util.List;
import java.util.Optional;

/**
 * Data Access Object for StaffMember entity
 *
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Repository
public interface StaffMemberDao extends JpaRepository<StaffMember, Long> {
    
    // Find staff member by email
    Optional<StaffMember> findByEmail(String email);
    
    // Find staff members by shelter ID
    List<StaffMember> findByPetShelterId(Long shelterId);
    
    // Find staff members by role
    List<StaffMember> findByRole(StaffMember.Role role);
    
    // Find active staff members by shelter ID
    List<StaffMember> findByPetShelterIdAndIsActiveTrue(Long shelterId);
    
    // Find staff members by role and shelter ID
    List<StaffMember> findByRoleAndPetShelterId(StaffMember.Role role, Long shelterId);
}

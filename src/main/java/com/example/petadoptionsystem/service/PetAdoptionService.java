package com.example.petadoptionsystem.service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.petadoptionsystem.dao.PetShelterDao;
import com.example.petadoptionsystem.dao.PetDao;
import com.example.petadoptionsystem.dao.AdopterDao;
import com.example.petadoptionsystem.dao.AdoptionApplicationDao;
import com.example.petadoptionsystem.dao.StaffMemberDao;
import com.example.petadoptionsystem.controller.model.PetShelterData;
import com.example.petadoptionsystem.controller.model.PetData;
import com.example.petadoptionsystem.controller.model.AdopterData;
import com.example.petadoptionsystem.controller.model.AdoptionApplicationData;
import com.example.petadoptionsystem.controller.model.StaffMemberData;
import com.example.petadoptionsystem.entity.PetShelter;
import com.example.petadoptionsystem.entity.Pet;
import com.example.petadoptionsystem.entity.Adopter;
import com.example.petadoptionsystem.entity.AdoptionApplication;
import com.example.petadoptionsystem.entity.StaffMember;

/**
 * Service class for Pet Adoption Management System
 * Handles all business logic and CRUD operations
 * 
 * @author [Your Name]
 * @version 1.0
 * @since 2024
 */
@Service
public class PetAdoptionService {

    @Autowired
    private PetShelterDao petShelterDao;
    
    @Autowired
    private PetDao petDao;
    
    @Autowired
    private AdopterDao adopterDao;
    
    @Autowired
    private AdoptionApplicationDao adoptionApplicationDao;
    
    @Autowired
    private StaffMemberDao staffMemberDao;

    // ==================== PET SHELTER OPERATIONS ====================
    
    @Transactional(readOnly = false)
    public PetShelterData savePetShelter(PetShelterData petShelterData) {
        PetShelter petShelter = findOrCreatePetShelter(petShelterData.getId());
        copyPetShelterFields(petShelter, petShelterData);
        return new PetShelterData(petShelterDao.save(petShelter));
    }
    
    @Transactional(readOnly = true)
    public List<PetShelterData> retrieveAllPetShelters() {
        List<PetShelter> petShelters = petShelterDao.findAll();
        return petShelters.stream()
                .map(petShelter -> {
                    PetShelterData data = new PetShelterData(petShelter);
                    // Clear relationships for summary view
                    data.getPets().clear();
                    data.getStaffMembers().clear();
                    data.getAdoptionApplications().clear();
                    return data;
                })
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public PetShelterData retrievePetShelterById(Long petShelterId) {
        PetShelter petShelter = findPetShelterById(petShelterId);
        return new PetShelterData(petShelter);
    }
    
    @Transactional(readOnly = false)
    public void deletePetShelterById(Long petShelterId) {
        PetShelter petShelter = findPetShelterById(petShelterId);
        petShelterDao.delete(petShelter);
    }

    // ==================== PET OPERATIONS ====================
    
    @Transactional(readOnly = false)
    public PetData savePet(PetData petData) {
        Pet pet = findOrCreatePet(petData.getId());
        copyPetFields(pet, petData);
        
        if (petData.getPetShelterId() != null) {
            PetShelter petShelter = findPetShelterById(petData.getPetShelterId());
            pet.setPetShelter(petShelter);
        }
        
        return new PetData(petDao.save(pet));
    }
    
    @Transactional(readOnly = true)
    public List<PetData> retrieveAllPets() {
        List<Pet> pets = petDao.findAll();
        return pets.stream()
                .map(pet -> {
                    PetData data = new PetData(pet);
                    data.getAdoptionApplications().clear(); // Clear for summary view
                    return data;
                })
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public PetData retrievePetById(Long petId) {
        Pet pet = findPetById(petId);
        return new PetData(pet);
    }
    
    @Transactional(readOnly = false)
    public void deletePetById(Long petId) {
        Pet pet = findPetById(petId);
        petDao.delete(pet);
    }
    
    @Transactional(readOnly = true)
    public List<PetData> retrievePetsByShelterId(Long shelterId) {
        List<Pet> pets = petDao.findByPetShelterId(shelterId);
        return pets.stream()
                .map(pet -> {
                    PetData data = new PetData(pet);
                    data.getAdoptionApplications().clear();
                    return data;
                })
                .collect(Collectors.toList());
    }

    // ==================== ADOPTER OPERATIONS ====================
    
    @Transactional(readOnly = false)
    public AdopterData saveAdopter(AdopterData adopterData) {
        Adopter adopter = findOrCreateAdopter(adopterData.getId());
        copyAdopterFields(adopter, adopterData);
        return new AdopterData(adopterDao.save(adopter));
    }
    
    @Transactional(readOnly = true)
    public List<AdopterData> retrieveAllAdopters() {
        List<Adopter> adopters = adopterDao.findAll();
        return adopters.stream()
                .map(adopter -> {
                    AdopterData data = new AdopterData(adopter);
                    data.getAdoptionApplications().clear(); // Clear for summary view
                    return data;
                })
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public AdopterData retrieveAdopterById(Long adopterId) {
        Adopter adopter = findAdopterById(adopterId);
        return new AdopterData(adopter);
    }
    
    @Transactional(readOnly = false)
    public void deleteAdopterById(Long adopterId) {
        Adopter adopter = findAdopterById(adopterId);
        adopterDao.delete(adopter);
    }

    // ==================== STAFF MEMBER OPERATIONS ====================
    
    @Transactional(readOnly = false)
    public StaffMemberData saveStaffMember(StaffMemberData staffMemberData) {
        StaffMember staffMember = findOrCreateStaffMember(staffMemberData.getId());
        copyStaffMemberFields(staffMember, staffMemberData);
        
        if (staffMemberData.getPetShelterId() != null) {
            PetShelter petShelter = findPetShelterById(staffMemberData.getPetShelterId());
            staffMember.setPetShelter(petShelter);
        }
        
        return new StaffMemberData(staffMemberDao.save(staffMember));
    }
    
    @Transactional(readOnly = true)
    public List<StaffMemberData> retrieveAllStaffMembers() {
        List<StaffMember> staffMembers = staffMemberDao.findAll();
        return staffMembers.stream()
                .map(staffMember -> {
                    StaffMemberData data = new StaffMemberData(staffMember);
                    data.getAdoptionApplications().clear(); // Clear for summary view
                    return data;
                })
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public StaffMemberData retrieveStaffMemberById(Long staffMemberId) {
        StaffMember staffMember = findStaffMemberById(staffMemberId);
        return new StaffMemberData(staffMember);
    }
    
    @Transactional(readOnly = false)
    public void deleteStaffMemberById(Long staffMemberId) {
        StaffMember staffMember = findStaffMemberById(staffMemberId);
        staffMemberDao.delete(staffMember);
    }

    // ==================== ADOPTION APPLICATION OPERATIONS ====================
    
    @Transactional(readOnly = false)
    public AdoptionApplicationData saveAdoptionApplication(AdoptionApplicationData applicationData) {
        AdoptionApplication application = findOrCreateAdoptionApplication(applicationData.getId());
        copyAdoptionApplicationFields(application, applicationData);
        
        if (applicationData.getPetId() != null) {
            Pet pet = findPetById(applicationData.getPetId());
            application.setPet(pet);
        }
        
        if (applicationData.getAdopterId() != null) {
            Adopter adopter = findAdopterById(applicationData.getAdopterId());
            application.setAdopter(adopter);
        }
        
        if (applicationData.getStaffMemberId() != null) {
            StaffMember staffMember = findStaffMemberById(applicationData.getStaffMemberId());
            application.setStaffMember(staffMember);
        }
        
        if (applicationData.getPetShelterId() != null) {
            PetShelter petShelter = findPetShelterById(applicationData.getPetShelterId());
            application.setPetShelter(petShelter);
        }
        
        return new AdoptionApplicationData(adoptionApplicationDao.save(application));
    }
    
    @Transactional(readOnly = true)
    public List<AdoptionApplicationData> retrieveAllAdoptionApplications() {
        List<AdoptionApplication> applications = adoptionApplicationDao.findAll();
        return applications.stream()
                .map(AdoptionApplicationData::new)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public AdoptionApplicationData retrieveAdoptionApplicationById(Long applicationId) {
        AdoptionApplication application = findAdoptionApplicationById(applicationId);
        return new AdoptionApplicationData(application);
    }
    
    @Transactional(readOnly = false)
    public void deleteAdoptionApplicationById(Long applicationId) {
        AdoptionApplication application = findAdoptionApplicationById(applicationId);
        adoptionApplicationDao.delete(application);
    }

    // ==================== HELPER METHODS ====================
    
    private PetShelter findOrCreatePetShelter(Long petShelterId) {
        if (petShelterId == null) {
            return new PetShelter();
        }
        return petShelterDao.findById(petShelterId)
                .orElseThrow(() -> new NoSuchElementException("Pet shelter with ID=" + petShelterId + " not found."));
    }
    
    private PetShelter findPetShelterById(Long petShelterId) {
        return petShelterDao.findById(petShelterId)
                .orElseThrow(() -> new NoSuchElementException("Pet shelter with ID=" + petShelterId + " not found."));
    }
    
    private void copyPetShelterFields(PetShelter petShelter, PetShelterData petShelterData) {
        petShelter.setName(petShelterData.getName());
        petShelter.setAddress(petShelterData.getAddress());
        petShelter.setPhone(petShelterData.getPhone());
        petShelter.setEmail(petShelterData.getEmail());
        petShelter.setCapacity(petShelterData.getCapacity());
        petShelter.setDescription(petShelterData.getDescription());
    }
    
    private Pet findOrCreatePet(Long petId) {
        if (petId == null) {
            return new Pet();
        }
        return petDao.findById(petId)
                .orElseThrow(() -> new NoSuchElementException("Pet with ID=" + petId + " not found."));
    }
    
    private Pet findPetById(Long petId) {
        return petDao.findById(petId)
                .orElseThrow(() -> new NoSuchElementException("Pet with ID=" + petId + " not found."));
    }
    
    private void copyPetFields(Pet pet, PetData petData) {
        pet.setName(petData.getName());
        pet.setBreed(petData.getBreed());
        pet.setAge(petData.getAge());
        pet.setGender(petData.getGender());
        pet.setHealthStatus(petData.getHealthStatus());
        pet.setAvailabilityStatus(petData.getAvailabilityStatus());
        pet.setDescription(petData.getDescription());
        pet.setWeight(petData.getWeight());
        pet.setColor(petData.getColor());
    }
    
    private Adopter findOrCreateAdopter(Long adopterId) {
        if (adopterId == null) {
            return new Adopter();
        }
        return adopterDao.findById(adopterId)
                .orElseThrow(() -> new NoSuchElementException("Adopter with ID=" + adopterId + " not found."));
    }
    
    private Adopter findAdopterById(Long adopterId) {
        return adopterDao.findById(adopterId)
                .orElseThrow(() -> new NoSuchElementException("Adopter with ID=" + adopterId + " not found."));
    }
    
    private void copyAdopterFields(Adopter adopter, AdopterData adopterData) {
        adopter.setFirstName(adopterData.getFirstName());
        adopter.setLastName(adopterData.getLastName());
        adopter.setEmail(adopterData.getEmail());
        adopter.setPhone(adopterData.getPhone());
        adopter.setAddress(adopterData.getAddress());
        adopter.setCity(adopterData.getCity());
        adopter.setState(adopterData.getState());
        adopter.setZipCode(adopterData.getZipCode());
        adopter.setPreferredPetTypes(adopterData.getPreferredPetTypes());
        adopter.setExperienceLevel(adopterData.getExperienceLevel());
        adopter.setHasYard(adopterData.getHasYard());
        adopter.setOtherPets(adopterData.getOtherPets());
        adopter.setChildren(adopterData.getChildren());
    }
    
    private StaffMember findOrCreateStaffMember(Long staffMemberId) {
        if (staffMemberId == null) {
            return new StaffMember();
        }
        return staffMemberDao.findById(staffMemberId)
                .orElseThrow(() -> new NoSuchElementException("Staff member with ID=" + staffMemberId + " not found."));
    }
    
    private StaffMember findStaffMemberById(Long staffMemberId) {
        return staffMemberDao.findById(staffMemberId)
                .orElseThrow(() -> new NoSuchElementException("Staff member with ID=" + staffMemberId + " not found."));
    }
    
    private void copyStaffMemberFields(StaffMember staffMember, StaffMemberData staffMemberData) {
        staffMember.setFirstName(staffMemberData.getFirstName());
        staffMember.setLastName(staffMemberData.getLastName());
        staffMember.setEmail(staffMemberData.getEmail());
        staffMember.setPhone(staffMemberData.getPhone());
        staffMember.setRole(staffMemberData.getRole());
        staffMember.setHireDate(staffMemberData.getHireDate());
        staffMember.setIsActive(staffMemberData.getIsActive());
        staffMember.setSpecialization(staffMemberData.getSpecialization());
    }
    
    private AdoptionApplication findOrCreateAdoptionApplication(Long applicationId) {
        if (applicationId == null) {
            return new AdoptionApplication();
        }
        return adoptionApplicationDao.findById(applicationId)
                .orElseThrow(() -> new NoSuchElementException("Adoption application with ID=" + applicationId + " not found."));
    }
    
    private AdoptionApplication findAdoptionApplicationById(Long applicationId) {
        return adoptionApplicationDao.findById(applicationId)
                .orElseThrow(() -> new NoSuchElementException("Adoption application with ID=" + applicationId + " not found."));
    }
    
    private void copyAdoptionApplicationFields(AdoptionApplication application, AdoptionApplicationData applicationData) {
        application.setApplicationDate(applicationData.getApplicationDate());
        application.setStatus(applicationData.getStatus());
        application.setNotes(applicationData.getNotes());
        application.setDecisionDate(applicationData.getDecisionDate());
        application.setDecisionNotes(applicationData.getDecisionNotes());
    }
}

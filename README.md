# Pet Adoption Management System

A comprehensive Spring Boot REST API for managing pet adoption processes, shelters, pets, adopters, staff members, and adoption applications.

## 🎯 Project Overview

This is a **Final Project** for Spring Boot development that implements a complete Pet Adoption Management System with full CRUD operations, complex relationships, and a RESTful API.

## 🏗️ Architecture

- **Framework**: Spring Boot 3.2.0
- **Database**: MySQL with JPA/Hibernate
- **API Documentation**: Swagger/OpenAPI
- **Build Tool**: Maven
- **Java Version**: 17

## 📊 Database Schema

### Entities & Relationships

1. **PetShelter** (1) ←→ (Many) **Pet**
2. **PetShelter** (1) ←→ (Many) **StaffMember**
3. **PetShelter** (1) ←→ (Many) **AdoptionApplication**
4. **Pet** (1) ←→ (Many) **AdoptionApplication**
5. **Adopter** (1) ←→ (Many) **AdoptionApplication**
6. **StaffMember** (1) ←→ (Many) **AdoptionApplication**

### Tables Created

- `pet_shelter` - Pet shelters and rescue organizations
- `pet` - Available pets for adoption
- `adopter` - Potential pet adopters
- `staff_member` - Shelter staff members
- `adoption_application` - Adoption applications (manages many-to-many relationships)

## 🚀 Features

### ✅ Core Requirements Met

- ✅ **3+ Entities with 3+ Tables**: 5 entities with 5 tables
- ✅ **Full CRUD Operations**: All entities have Create, Read, Update, Delete operations
- ✅ **One-to-Many Relationships**: Multiple relationships implemented
- ✅ **Many-to-Many Relationships**: Pet ↔ Adopter through AdoptionApplication
- ✅ **REST API**: Complete RESTful endpoints for all entities
- ✅ **Database Integration**: MySQL with JPA/Hibernate
- ✅ **API Documentation**: Swagger/OpenAPI integration

### 🔧 Technical Features

- **Layered Architecture**: Controller → Service → DAO → Entity
- **DTO Pattern**: Data Transfer Objects for API communication
- **Transaction Management**: Proper `@Transactional` annotations
- **Error Handling**: Comprehensive exception handling
- **Validation**: Input validation with Spring Boot Validation
- **Logging**: Structured logging throughout the application

## 📁 Project Structure

```
pet-adoption-system/
├── src/
│   ├── main/
│   │   ├── java/com/example/petadoptionsystem/
│   │   │   ├── PetAdoptionSystemApplication.java
│   │   │   ├── entity/
│   │   │   │   ├── PetShelter.java
│   │   │   │   ├── Pet.java
│   │   │   │   ├── Adopter.java
│   │   │   │   ├── StaffMember.java
│   │   │   │   └── AdoptionApplication.java
│   │   │   ├── dao/
│   │   │   │   ├── PetShelterDao.java
│   │   │   │   ├── PetDao.java
│   │   │   │   ├── AdopterDao.java
│   │   │   │   ├── StaffMemberDao.java
│   │   │   │   └── AdoptionApplicationDao.java
│   │   │   ├── service/
│   │   │   │   └── PetAdoptionService.java
│   │   │   └── controller/
│   │   │       └── model/
│   │   │           ├── PetShelterData.java
│   │   │           ├── PetData.java
│   │   │           ├── AdopterData.java
│   │   │           ├── StaffMemberData.java
│   │   │           └── AdoptionApplicationData.java
│   │   └── resources/
│   │       └── application.yaml
├── pom.xml
└── README.md
```

## 🛠️ Setup Instructions

### Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

### Database Setup

1. Create MySQL database:
```sql
CREATE DATABASE pet_adoption_system;
CREATE USER 'pet_adoption'@'localhost' IDENTIFIED BY 'pet_adoption';
GRANT ALL PRIVILEGES ON pet_adoption_system.* TO 'pet_adoption'@'localhost';
FLUSH PRIVILEGES;
```

### Application Setup

1. Clone the repository
2. Navigate to project directory: `cd pet-adoption-system`
3. Build the project: `mvn clean install`
4. Run the application: `mvn spring-boot:run`

### Access Points

- **Application**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs

## 📋 API Endpoints

### Pet Shelter Management
- `GET /api/pet-shelters` - Get all pet shelters
- `GET /api/pet-shelters/{id}` - Get pet shelter by ID
- `POST /api/pet-shelters` - Create new pet shelter
- `PUT /api/pet-shelters/{id}` - Update pet shelter
- `DELETE /api/pet-shelters/{id}` - Delete pet shelter

### Pet Management
- `GET /api/pets` - Get all pets
- `GET /api/pets/{id}` - Get pet by ID
- `GET /api/pets/shelter/{shelterId}` - Get pets by shelter
- `POST /api/pets` - Create new pet
- `PUT /api/pets/{id}` - Update pet
- `DELETE /api/pets/{id}` - Delete pet

### Adopter Management
- `GET /api/adopters` - Get all adopters
- `GET /api/adopters/{id}` - Get adopter by ID
- `POST /api/adopters` - Create new adopter
- `PUT /api/adopters/{id}` - Update adopter
- `DELETE /api/adopters/{id}` - Delete adopter

### Staff Member Management
- `GET /api/staff-members` - Get all staff members
- `GET /api/staff-members/{id}` - Get staff member by ID
- `POST /api/staff-members` - Create new staff member
- `PUT /api/staff-members/{id}` - Update staff member
- `DELETE /api/staff-members/{id}` - Delete staff member

### Adoption Application Management
- `GET /api/adoption-applications` - Get all applications
- `GET /api/adoption-applications/{id}` - Get application by ID
- `POST /api/adoption-applications` - Create new application
- `PUT /api/adoption-applications/{id}` - Update application
- `DELETE /api/adoption-applications/{id}` - Delete application

## 🧪 Testing

### Using Postman/ARC

1. Import the API endpoints into Postman or ARC
2. Use the sample JSON payloads provided in the Swagger documentation
3. Test all CRUD operations for each entity

### Sample JSON Payloads

#### Create Pet Shelter
```json
{
  "name": "Happy Paws Shelter",
  "address": "123 Main Street, City, State 12345",
  "phone": "555-123-4567",
  "email": "info@happypaws.org",
  "capacity": 100,
  "description": "A loving home for abandoned pets"
}
```

#### Create Pet
```json
{
  "name": "Buddy",
  "breed": "Golden Retriever",
  "age": 3,
  "gender": "MALE",
  "healthStatus": "HEALTHY",
  "availabilityStatus": "AVAILABLE",
  "description": "Friendly and energetic dog",
  "weight": 65.5,
  "color": "Golden",
  "petShelterId": 1
}
```

## 🔍 Key Implementation Details

### Enums Used
- **Pet.Gender**: MALE, FEMALE, UNKNOWN
- **Pet.HealthStatus**: HEALTHY, MINOR_ISSUES, MAJOR_ISSUES, UNDER_TREATMENT, RECOVERING
- **Pet.AvailabilityStatus**: AVAILABLE, PENDING_ADOPTION, ADOPTED, UNAVAILABLE
- **Adopter.ExperienceLevel**: NONE, BEGINNER, INTERMEDIATE, EXPERIENCED, EXPERT
- **StaffMember.Role**: ADMIN, CASE_WORKER, VET_TECH, VOLUNTEER, MANAGER, RECEPTIONIST
- **AdoptionApplication.ApplicationStatus**: PENDING, UNDER_REVIEW, APPROVED, REJECTED, COMPLETED, CANCELLED

### Relationships
- **One-to-Many**: PetShelter → Pet, StaffMember, AdoptionApplication
- **Many-to-One**: Pet, StaffMember, AdoptionApplication → PetShelter
- **Many-to-Many**: Pet ↔ Adopter (through AdoptionApplication)

### Transaction Management
- All write operations use `@Transactional(readOnly = false)`
- All read operations use `@Transactional(readOnly = true)`
- Proper exception handling with meaningful error messages

## 🎓 Learning Outcomes

This project demonstrates:
- Spring Boot application development
- JPA/Hibernate entity relationships
- RESTful API design and implementation
- Layered architecture patterns
- Database design and management
- API documentation with Swagger
- Transaction management
- Error handling and validation

## 📝 Notes

- The application uses `ddl-auto: update` for automatic schema generation
- All entities include proper JPA annotations and Lombok for boilerplate reduction
- The service layer handles all business logic and entity relationships
- DTOs are used to prevent circular references in JSON serialization
- Custom query methods are available in DAO interfaces for specific use cases

## 🤝 Contributing

This is a final project submission. For educational purposes, feel free to use as a reference for Spring Boot development patterns and best practices.

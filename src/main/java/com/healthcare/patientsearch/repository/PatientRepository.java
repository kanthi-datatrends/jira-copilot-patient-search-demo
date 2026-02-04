package com.healthcare.patientsearch.repository;

import com.healthcare.patientsearch.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Patient entity.
 * SCRUM-5: Implement Patient Search Functionality
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    
    /**
     * Search patients by last name (case-insensitive, partial match).
     * Returns only active patients ordered by last name.
     * 
     * @param lastName The last name to search for (minimum 2 characters)
     * @param pageable Pagination parameters (max 50 results per page)
     * @return Page of matching patients
     */
    @Query("SELECT p FROM Patient p WHERE LOWER(p.lastName) LIKE LOWER(CONCAT('%', :lastName, '%')) " +
           "AND p.active = true ORDER BY p.lastName, p.firstName")
    Page<Patient> searchByLastName(@Param("lastName") String lastName, Pageable pageable);
    
    /**
     * Find patients by exact last name match (case-insensitive).
     * 
     * @param lastName The exact last name to search for
     * @param pageable Pagination parameters
     * @return Page of matching patients
     */
    Page<Patient> findByLastNameIgnoreCaseAndActiveTrue(String lastName, Pageable pageable);
}

package com.healthcare.patientsearch.service;

import com.healthcare.patientsearch.dto.PatientDTO;
import com.healthcare.patientsearch.dto.PatientSearchResponse;
import com.healthcare.patientsearch.entity.Patient;
import com.healthcare.patientsearch.exception.InvalidSearchException;
import com.healthcare.patientsearch.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for Patient search operations.
 * SCRUM-5: Implement Patient Search Functionality
 * 
 * Implements requirements:
 * - Minimum 2 characters for search
 * - Case-insensitive search
 * - Maximum 50 results per page with pagination
 * - Response time optimization
 */
@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PatientService {
    
    private static final int MIN_SEARCH_LENGTH = 2;
    private static final int MAX_PAGE_SIZE = 50;
    private static final int DEFAULT_PAGE_SIZE = 20;
    
    private final PatientRepository patientRepository;
    
    /**
     * Search patients by last name with pagination.
     * 
     * @param lastName The last name to search for (minimum 2 characters)
     * @param page The page number (0-indexed)
     * @param size The page size (max 50)
     * @return PatientSearchResponse containing search results
     * @throws InvalidSearchException if search criteria are invalid
     */
    public PatientSearchResponse searchByLastName(String lastName, int page, int size) {
        long startTime = System.currentTimeMillis();
        
        // Validate input
        validateSearchCriteria(lastName, size);
        
        // Create pageable with max size constraint
        int pageSize = Math.min(size, MAX_PAGE_SIZE);
        Pageable pageable = PageRequest.of(page, pageSize);
        
        // Execute search
        Page<Patient> patientPage = patientRepository.searchByLastName(lastName.trim(), pageable);
        
        // Convert to DTOs
        List<PatientDTO> patientDTOs = patientPage.getContent().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        // Build response
        PatientSearchResponse response = PatientSearchResponse.builder()
                .patients(patientDTOs)
                .currentPage(patientPage.getNumber())
                .totalPages(patientPage.getTotalPages())
                .totalElements(patientPage.getTotalElements())
                .pageSize(patientPage.getSize())
                .hasNext(patientPage.hasNext())
                .hasPrevious(patientPage.hasPrevious())
                .build();
        
        long duration = System.currentTimeMillis() - startTime;
        log.info("Patient search for lastName='{}' completed in {}ms. Found {} results.", 
                lastName, duration, patientPage.getTotalElements());
        
        return response;
    }
    
    /**
     * Validate search criteria according to acceptance criteria.
     * 
     * @param lastName The last name to validate
     * @param size The page size to validate
     * @throws InvalidSearchException if validation fails
     */
    private void validateSearchCriteria(String lastName, int size) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new InvalidSearchException("Last name cannot be empty");
        }
        
        if (lastName.trim().length() < MIN_SEARCH_LENGTH) {
            throw new InvalidSearchException(
                String.format("Last name must be at least %d characters", MIN_SEARCH_LENGTH)
            );
        }
        
        if (size <= 0) {
            throw new InvalidSearchException("Page size must be greater than 0");
        }
    }
    
    /**
     * Convert Patient entity to PatientDTO.
     * 
     * @param patient The patient entity
     * @return PatientDTO
     */
    private PatientDTO convertToDTO(Patient patient) {
        return PatientDTO.builder()
                .patientId(patient.getPatientId())
                .fullName(patient.getFullName())
                .dateOfBirth(patient.getDateOfBirth())
                .lastVisitDate(patient.getLastVisitDate())
                .email(patient.getEmail())
                .phone(patient.getPhone())
                .build();
    }
}

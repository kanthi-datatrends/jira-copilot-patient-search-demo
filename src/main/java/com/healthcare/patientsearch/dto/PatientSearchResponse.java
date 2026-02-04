package com.healthcare.patientsearch.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Paginated response wrapper for patient search results.
 * SCRUM-5: Implement Patient Search Functionality
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientSearchResponse {
    
    private List<PatientDTO> patients;
    
    private int currentPage;
    
    private int totalPages;
    
    private long totalElements;
    
    private int pageSize;
    
    private boolean hasNext;
    
    private boolean hasPrevious;
}

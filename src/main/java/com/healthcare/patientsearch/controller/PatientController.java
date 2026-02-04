package com.healthcare.patientsearch.controller;

import com.healthcare.patientsearch.dto.PatientSearchResponse;
import com.healthcare.patientsearch.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for Patient search operations.
 * SCRUM-5: Implement Patient Search Functionality
 * 
 * Endpoints:
 * - GET /api/patients/search?lastName={lastName}&page={page}&size={size}
 */
@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Patient Search", description = "APIs for searching patient records")
public class PatientController {
    
    private final PatientService patientService;
    
    /**
     * Search patients by last name.
     * 
     * @param lastName The last name to search for (minimum 2 characters, case-insensitive)
     * @param page The page number (0-indexed, default 0)
     * @param size The page size (max 50, default 20)
     * @return ResponseEntity containing PatientSearchResponse
     */
    @Operation(
        summary = "Search patients by last name",
        description = "Search for patients by their last name with pagination. " +
                     "Search is case-insensitive and returns max 50 results per page."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved search results"),
        @ApiResponse(responseCode = "400", description = "Invalid search criteria"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/search")
    public ResponseEntity<PatientSearchResponse> searchPatients(
            @Parameter(description = "Last name to search for (minimum 2 characters)", required = true)
            @RequestParam String lastName,
            
            @Parameter(description = "Page number (0-indexed)")
            @RequestParam(defaultValue = "0") int page,
            
            @Parameter(description = "Page size (maximum 50)")
            @RequestParam(defaultValue = "20") int size) {
        
        log.debug("Searching patients with lastName='{}', page={}, size={}", lastName, page, size);
        
        PatientSearchResponse response = patientService.searchByLastName(lastName, page, size);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Health check endpoint.
     * 
     * @return Simple OK response
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Patient Search Service is running");
    }
}

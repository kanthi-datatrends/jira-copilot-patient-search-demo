package com.healthcare.patientsearch.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO for Patient search results.
 * SCRUM-5: Implement Patient Search Functionality
 * 
 * Response format as per acceptance criteria:
 * - Patient ID
 * - Full Name
 * - Date of Birth
 * - Last Visit Date
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientDTO {
    
    private Long patientId;
    
    private String fullName;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate lastVisitDate;
    
    private String email;
    
    private String phone;
}

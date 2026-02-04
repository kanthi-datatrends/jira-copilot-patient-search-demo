package com.healthcare.patientsearch.controller;

import com.healthcare.patientsearch.dto.PatientDTO;
import com.healthcare.patientsearch.dto.PatientSearchResponse;
import com.healthcare.patientsearch.exception.InvalidSearchException;
import com.healthcare.patientsearch.service.PatientService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Unit tests for PatientController.
 * SCRUM-5: Implement Patient Search Functionality
 * Target: 80% code coverage
 */
@WebMvcTest(PatientController.class)
@DisplayName("PatientController Tests")
class PatientControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private PatientService patientService;
    
    private PatientSearchResponse mockResponse;
    
    @BeforeEach
    void setUp() {
        PatientDTO patient1 = PatientDTO.builder()
                .patientId(1L)
                .fullName("John Smith")
                .dateOfBirth(LocalDate.of(1980, 5, 15))
                .lastVisitDate(LocalDate.of(2025, 12, 1))
                .email("john.smith@email.com")
                .phone("555-0001")
                .build();
        
        PatientDTO patient2 = PatientDTO.builder()
                .patientId(2L)
                .fullName("Jane Smithson")
                .dateOfBirth(LocalDate.of(1990, 3, 20))
                .lastVisitDate(LocalDate.of(2026, 1, 15))
                .email("jane.smithson@email.com")
                .phone("555-0002")
                .build();
        
        mockResponse = PatientSearchResponse.builder()
                .patients(Arrays.asList(patient1, patient2))
                .currentPage(0)
                .totalPages(1)
                .totalElements(2L)
                .pageSize(20)
                .hasNext(false)
                .hasPrevious(false)
                .build();
    }
    
    @Test
    @DisplayName("GET /api/patients/search - Success")
    void testSearchPatients_Success() throws Exception {
        // Arrange
        when(patientService.searchByLastName(eq("Smith"), eq(0), eq(20)))
                .thenReturn(mockResponse);
        
        // Act & Assert
        mockMvc.perform(get("/api/patients/search")
                        .param("lastName", "Smith")
                        .param("page", "0")
                        .param("size", "20")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.patients").isArray())
                .andExpect(jsonPath("$.patients.length()").value(2))
                .andExpect(jsonPath("$.patients[0].patientId").value(1))
                .andExpect(jsonPath("$.patients[0].fullName").value("John Smith"))
                .andExpect(jsonPath("$.patients[0].dateOfBirth").value("1980-05-15"))
                .andExpect(jsonPath("$.patients[0].lastVisitDate").value("2025-12-01"))
                .andExpect(jsonPath("$.currentPage").value(0))
                .andExpect(jsonPath("$.totalPages").value(1))
                .andExpect(jsonPath("$.totalElements").value(2));
        
        verify(patientService, times(1)).searchByLastName("Smith", 0, 20);
    }
    
    @Test
    @DisplayName("GET /api/patients/search - With default pagination")
    void testSearchPatients_DefaultPagination() throws Exception {
        // Arrange
        when(patientService.searchByLastName(eq("Smith"), eq(0), eq(20)))
                .thenReturn(mockResponse);
        
        // Act & Assert
        mockMvc.perform(get("/api/patients/search")
                        .param("lastName", "Smith")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.currentPage").value(0))
                .andExpect(jsonPath("$.pageSize").value(20));
        
        verify(patientService, times(1)).searchByLastName("Smith", 0, 20);
    }
    
    @Test
    @DisplayName("GET /api/patients/search - Empty results")
    void testSearchPatients_EmptyResults() throws Exception {
        // Arrange
        PatientSearchResponse emptyResponse = PatientSearchResponse.builder()
                .patients(Collections.emptyList())
                .currentPage(0)
                .totalPages(0)
                .totalElements(0L)
                .pageSize(20)
                .hasNext(false)
                .hasPrevious(false)
                .build();
        
        when(patientService.searchByLastName(eq("Nonexistent"), eq(0), eq(20)))
                .thenReturn(emptyResponse);
        
        // Act & Assert
        mockMvc.perform(get("/api/patients/search")
                        .param("lastName", "Nonexistent")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.patients").isEmpty())
                .andExpect(jsonPath("$.totalElements").value(0));
        
        verify(patientService, times(1)).searchByLastName("Nonexistent", 0, 20);
    }
    
    @Test
    @DisplayName("GET /api/patients/search - Invalid search (too short)")
    void testSearchPatients_InvalidSearch() throws Exception {
        // Arrange
        when(patientService.searchByLastName(eq("S"), eq(0), eq(20)))
                .thenThrow(new InvalidSearchException("Last name must be at least 2 characters"));
        
        // Act & Assert
        mockMvc.perform(get("/api/patients/search")
                        .param("lastName", "S")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("Last name must be at least 2 characters"));
        
        verify(patientService, times(1)).searchByLastName("S", 0, 20);
    }
    
    @Test
    @DisplayName("GET /api/patients/search - Missing required parameter")
    void testSearchPatients_MissingParameter() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/patients/search")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
        
        verify(patientService, never()).searchByLastName(any(), any(Integer.class), any(Integer.class));
    }
    
    @Test
    @DisplayName("GET /api/patients/search - With custom pagination")
    void testSearchPatients_CustomPagination() throws Exception {
        // Arrange
        PatientSearchResponse customResponse = PatientSearchResponse.builder()
                .patients(Collections.singletonList(mockResponse.getPatients().get(0)))
                .currentPage(1)
                .totalPages(2)
                .totalElements(2L)
                .pageSize(1)
                .hasNext(false)
                .hasPrevious(true)
                .build();
        
        when(patientService.searchByLastName(eq("Smith"), eq(1), eq(1)))
                .thenReturn(customResponse);
        
        // Act & Assert
        mockMvc.perform(get("/api/patients/search")
                        .param("lastName", "Smith")
                        .param("page", "1")
                        .param("size", "1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.currentPage").value(1))
                .andExpect(jsonPath("$.pageSize").value(1))
                .andExpect(jsonPath("$.hasPrevious").value(true));
        
        verify(patientService, times(1)).searchByLastName("Smith", 1, 1);
    }
    
    @Test
    @DisplayName("GET /api/patients/health - Success")
    void testHealth() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/patients/health")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("Patient Search Service is running"));
    }
    
    @Test
    @DisplayName("GET /api/patients/search - Case insensitive search")
    void testSearchPatients_CaseInsensitive() throws Exception {
        // Arrange
        when(patientService.searchByLastName(eq("SMITH"), eq(0), eq(20)))
                .thenReturn(mockResponse);
        
        // Act & Assert
        mockMvc.perform(get("/api/patients/search")
                        .param("lastName", "SMITH")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.patients").isArray());
        
        verify(patientService, times(1)).searchByLastName("SMITH", 0, 20);
    }
}

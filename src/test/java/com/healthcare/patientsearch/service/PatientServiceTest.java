package com.healthcare.patientsearch.service;

import com.healthcare.patientsearch.dto.PatientSearchResponse;
import com.healthcare.patientsearch.entity.Patient;
import com.healthcare.patientsearch.exception.InvalidSearchException;
import com.healthcare.patientsearch.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Unit tests for PatientService.
 * SCRUM-5: Implement Patient Search Functionality
 * Target: 80% code coverage
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("PatientService Tests")
class PatientServiceTest {
    
    @Mock
    private PatientRepository patientRepository;
    
    @InjectMocks
    private PatientService patientService;
    
    private List<Patient> mockPatients;
    
    @BeforeEach
    void setUp() {
        // Create mock patient data
        Patient patient1 = new Patient();
        patient1.setPatientId(1L);
        patient1.setFirstName("John");
        patient1.setLastName("Smith");
        patient1.setDateOfBirth(LocalDate.of(1980, 5, 15));
        patient1.setLastVisitDate(LocalDate.of(2025, 12, 1));
        patient1.setEmail("john.smith@email.com");
        patient1.setPhone("555-0001");
        patient1.setActive(true);
        
        Patient patient2 = new Patient();
        patient2.setPatientId(2L);
        patient2.setFirstName("Jane");
        patient2.setLastName("Smithson");
        patient2.setDateOfBirth(LocalDate.of(1990, 3, 20));
        patient2.setLastVisitDate(LocalDate.of(2026, 1, 15));
        patient2.setEmail("jane.smithson@email.com");
        patient2.setPhone("555-0002");
        patient2.setActive(true);
        
        mockPatients = Arrays.asList(patient1, patient2);
    }
    
    @Test
    @DisplayName("Should successfully search patients by last name")
    void testSearchByLastName_Success() {
        // Arrange
        String lastName = "Smith";
        int page = 0;
        int size = 20;
        Page<Patient> patientPage = new PageImpl<>(mockPatients, PageRequest.of(page, size), mockPatients.size());
        
        when(patientRepository.searchByLastName(eq(lastName), any(Pageable.class)))
                .thenReturn(patientPage);
        
        // Act
        PatientSearchResponse response = patientService.searchByLastName(lastName, page, size);
        
        // Assert
        assertNotNull(response);
        assertEquals(2, response.getPatients().size());
        assertEquals(0, response.getCurrentPage());
        assertEquals(1, response.getTotalPages());
        assertEquals(2, response.getTotalElements());
        assertEquals("John Smith", response.getPatients().get(0).getFullName());
        
        verify(patientRepository, times(1)).searchByLastName(eq(lastName), any(Pageable.class));
    }
    
    @Test
    @DisplayName("Should handle empty search results")
    void testSearchByLastName_EmptyResults() {
        // Arrange
        String lastName = "Nonexistent";
        int page = 0;
        int size = 20;
        Page<Patient> emptyPage = new PageImpl<>(Collections.emptyList(), PageRequest.of(page, size), 0);
        
        when(patientRepository.searchByLastName(eq(lastName), any(Pageable.class)))
                .thenReturn(emptyPage);
        
        // Act
        PatientSearchResponse response = patientService.searchByLastName(lastName, page, size);
        
        // Assert
        assertNotNull(response);
        assertEquals(0, response.getPatients().size());
        assertEquals(0, response.getTotalElements());
    }
    
    @Test
    @DisplayName("Should throw exception when last name is too short")
    void testSearchByLastName_TooShort() {
        // Arrange
        String lastName = "S";
        
        // Act & Assert
        InvalidSearchException exception = assertThrows(
                InvalidSearchException.class,
                () -> patientService.searchByLastName(lastName, 0, 20)
        );
        
        assertTrue(exception.getMessage().contains("at least 2 characters"));
        verify(patientRepository, never()).searchByLastName(any(), any());
    }
    
    @Test
    @DisplayName("Should throw exception when last name is null")
    void testSearchByLastName_NullLastName() {
        // Act & Assert
        InvalidSearchException exception = assertThrows(
                InvalidSearchException.class,
                () -> patientService.searchByLastName(null, 0, 20)
        );
        
        assertEquals("Last name cannot be empty", exception.getMessage());
        verify(patientRepository, never()).searchByLastName(any(), any());
    }
    
    @Test
    @DisplayName("Should throw exception when last name is empty")
    void testSearchByLastName_EmptyLastName() {
        // Act & Assert
        InvalidSearchException exception = assertThrows(
                InvalidSearchException.class,
                () -> patientService.searchByLastName("  ", 0, 20)
        );
        
        assertEquals("Last name cannot be empty", exception.getMessage());
        verify(patientRepository, never()).searchByLastName(any(), any());
    }
    
    @Test
    @DisplayName("Should throw exception when page size is invalid")
    void testSearchByLastName_InvalidPageSize() {
        // Act & Assert
        InvalidSearchException exception = assertThrows(
                InvalidSearchException.class,
                () -> patientService.searchByLastName("Smith", 0, 0)
        );
        
        assertTrue(exception.getMessage().contains("greater than 0"));
        verify(patientRepository, never()).searchByLastName(any(), any());
    }
    
    @Test
    @DisplayName("Should limit page size to maximum 50")
    void testSearchByLastName_MaxPageSize() {
        // Arrange
        String lastName = "Smith";
        int requestedSize = 100;
        Page<Patient> patientPage = new PageImpl<>(mockPatients, PageRequest.of(0, 50), mockPatients.size());
        
        when(patientRepository.searchByLastName(eq(lastName), any(Pageable.class)))
                .thenReturn(patientPage);
        
        // Act
        PatientSearchResponse response = patientService.searchByLastName(lastName, 0, requestedSize);
        
        // Assert
        assertNotNull(response);
        verify(patientRepository, times(1)).searchByLastName(eq(lastName), argThat(pageable -> 
                pageable.getPageSize() == 50
        ));
    }
    
    @Test
    @DisplayName("Should trim whitespace from last name")
    void testSearchByLastName_TrimWhitespace() {
        // Arrange
        String lastName = "  Smith  ";
        Page<Patient> patientPage = new PageImpl<>(mockPatients, PageRequest.of(0, 20), mockPatients.size());
        
        when(patientRepository.searchByLastName(eq("Smith"), any(Pageable.class)))
                .thenReturn(patientPage);
        
        // Act
        PatientSearchResponse response = patientService.searchByLastName(lastName, 0, 20);
        
        // Assert
        assertNotNull(response);
        verify(patientRepository, times(1)).searchByLastName(eq("Smith"), any(Pageable.class));
    }
    
    @Test
    @DisplayName("Should handle pagination correctly")
    void testSearchByLastName_Pagination() {
        // Arrange
        String lastName = "Smith";
        int page = 1;
        int size = 1;
        Page<Patient> patientPage = new PageImpl<>(
                Collections.singletonList(mockPatients.get(1)), 
                PageRequest.of(page, size), 
                mockPatients.size()
        );
        
        when(patientRepository.searchByLastName(eq(lastName), any(Pageable.class)))
                .thenReturn(patientPage);
        
        // Act
        PatientSearchResponse response = patientService.searchByLastName(lastName, page, size);
        
        // Assert
        assertNotNull(response);
        assertEquals(1, response.getCurrentPage());
        assertEquals(2, response.getTotalPages());
        assertEquals(2, response.getTotalElements());
        assertTrue(response.isHasPrevious());
        assertFalse(response.isHasNext());
    }
    
    @Test
    @DisplayName("Should map Patient entity to DTO correctly")
    void testSearchByLastName_DTOMapping() {
        // Arrange
        String lastName = "Smith";
        Page<Patient> patientPage = new PageImpl<>(mockPatients, PageRequest.of(0, 20), mockPatients.size());
        
        when(patientRepository.searchByLastName(eq(lastName), any(Pageable.class)))
                .thenReturn(patientPage);
        
        // Act
        PatientSearchResponse response = patientService.searchByLastName(lastName, 0, 20);
        
        // Assert
        assertEquals(1L, response.getPatients().get(0).getPatientId());
        assertEquals("John Smith", response.getPatients().get(0).getFullName());
        assertEquals(LocalDate.of(1980, 5, 15), response.getPatients().get(0).getDateOfBirth());
        assertEquals(LocalDate.of(2025, 12, 1), response.getPatients().get(0).getLastVisitDate());
        assertEquals("john.smith@email.com", response.getPatients().get(0).getEmail());
        assertEquals("555-0001", response.getPatients().get(0).getPhone());
    }
}

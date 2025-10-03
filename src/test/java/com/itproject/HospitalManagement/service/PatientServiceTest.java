package com.itproject.HospitalManagement.service;

import com.itproject.HospitalManagement.dto.PatientResponseDto;
import com.itproject.HospitalManagement.entity.Patient;
import com.itproject.HospitalManagement.repository.PatientRepository;
import com.itproject.HospitalManagement.type.BloodGroupTypeEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private PatientService patientService;

    private Patient patient;
    private PatientResponseDto patientResponseDto;

    @BeforeEach
    void setUp() {
        patient = new Patient();
        patient.setId(1L);
        patient.setName("John Doe");
        patient.setEmail("john@example.com");
        patient.setGender("Male");
        patient.setBloodGroup(BloodGroupTypeEnum.A_POSITIVE);
        patient.setDateOfBirth(LocalDate.of(1990, 1, 1));
        patient.setAppointments(new ArrayList<>());

        patientResponseDto = new PatientResponseDto();
        patientResponseDto.setId(1L);
        patientResponseDto.setName("John Doe");
        patientResponseDto.setGender("Male");
        patientResponseDto.setBloodGroup(BloodGroupTypeEnum.A_POSITIVE);
        patientResponseDto.setBirthDate(LocalDate.of(1990, 1, 1));
    }

    @Test
    void shouldGetPatientByIdSuccessfully() {
        // Given
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(modelMapper.map(any(Patient.class), eq(PatientResponseDto.class)))
                .thenReturn(patientResponseDto);

        // When
        PatientResponseDto result = patientService.getPatientById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("John Doe");
        assertThat(result.getGender()).isEqualTo("Male");
        verify(patientRepository, times(1)).findById(1L);
    }

    @Test
    void shouldReturnNullWhenPatientNotFound() {
        // Given
        when(patientRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        PatientResponseDto result = patientService.getPatientById(999L);

        // Then
        assertThat(result).isNull();
        verify(patientRepository, times(1)).findById(999L);
    }

    @Test
    void shouldGetAllPatientsWithPagination() {
        // Given
        Patient patient2 = new Patient();
        patient2.setId(2L);
        patient2.setName("Jane Smith");
        patient2.setEmail("jane@example.com");

        List<Patient> patients = Arrays.asList(patient, patient2);
        Page<Patient> patientPage = new PageImpl<>(patients);

        PatientResponseDto dto2 = new PatientResponseDto();
        dto2.setId(2L);
        dto2.setName("Jane Smith");

        when(patientRepository.findAllPatients(any(PageRequest.class))).thenReturn(patientPage);
        when(modelMapper.map(eq(patient), eq(PatientResponseDto.class)))
                .thenReturn(patientResponseDto);
        when(modelMapper.map(eq(patient2), eq(PatientResponseDto.class)))
                .thenReturn(dto2);

        // When
        List<PatientResponseDto> result = patientService.getAllPatients(0, 10);

        // Then
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getName()).isEqualTo("John Doe");
        assertThat(result.get(1).getName()).isEqualTo("Jane Smith");
        verify(patientRepository, times(1)).findAllPatients(any(PageRequest.class));
    }

    @Test
    void shouldReturnEmptyListWhenNoPatientsFound() {
        // Given
        Page<Patient> emptyPage = new PageImpl<>(new ArrayList<>());
        when(patientRepository.findAllPatients(any(PageRequest.class)))
                .thenReturn(emptyPage);

        // When
        List<PatientResponseDto> result = patientService.getAllPatients(0, 10);

        // Then
        assertThat(result).isEmpty();
        verify(patientRepository, times(1)).findAllPatients(any(PageRequest.class));
    }
}

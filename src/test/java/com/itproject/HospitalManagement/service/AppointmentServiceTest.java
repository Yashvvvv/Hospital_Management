package com.itproject.HospitalManagement.service;

import com.itproject.HospitalManagement.dto.AppointmentResponseDto;
import com.itproject.HospitalManagement.dto.CreateAppointmentRequestDto;
import com.itproject.HospitalManagement.entity.Appointment;
import com.itproject.HospitalManagement.entity.Doctor;
import com.itproject.HospitalManagement.entity.Patient;
import com.itproject.HospitalManagement.error.ResourceNotFoundException;
import com.itproject.HospitalManagement.repository.AppointmentRepository;
import com.itproject.HospitalManagement.repository.DoctorRepository;
import com.itproject.HospitalManagement.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private AppointmentService appointmentService;

    private Patient patient;
    private Doctor doctor;
    private CreateAppointmentRequestDto appointmentRequest;
    private Appointment appointment;
    private AppointmentResponseDto appointmentResponseDto;

    @BeforeEach
    void setUp() {
        patient = new Patient();
        patient.setId(1L);
        patient.setName("John Doe");
        patient.setEmail("john@example.com");
        patient.setAppointments(new ArrayList<>());

        doctor = Doctor.builder()
                .id(1L)
                .name("Dr. Smith")
                .specialization("Cardiology")
                .appointments(new ArrayList<>())
                .build();

        appointmentRequest = new CreateAppointmentRequestDto();
        appointmentRequest.setDoctorId(1L);
        appointmentRequest.setPatientId(1L);
        appointmentRequest.setAppointmentTime(LocalDateTime.now().plusDays(1));
        appointmentRequest.setReason("Regular checkup");

        appointment = Appointment.builder()
                .id(1L)
                .appointmentTime(appointmentRequest.getAppointmentTime())
                .reason(appointmentRequest.getReason())
                .patient(patient)
                .doctor(doctor)
                .build();

        appointmentResponseDto = new AppointmentResponseDto();
        appointmentResponseDto.setId(1L);
        appointmentResponseDto.setReason("Regular checkup");
    }

    @Test
    void shouldCreateNewAppointmentSuccessfully() {
        // Given
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);
        when(modelMapper.map(any(Appointment.class), eq(AppointmentResponseDto.class)))
                .thenReturn(appointmentResponseDto);

        // When
        AppointmentResponseDto result = appointmentService.createNewAppointment(appointmentRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getReason()).isEqualTo("Regular checkup");
        verify(appointmentRepository, times(1)).save(any(Appointment.class));
        verify(doctorRepository, times(1)).findById(1L);
        verify(patientRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDoctorNotFound() {
        // Given
        when(doctorRepository.findById(999L)).thenReturn(Optional.empty());
        appointmentRequest.setDoctorId(999L);

        // When & Then
        assertThatThrownBy(() -> appointmentService.createNewAppointment(appointmentRequest))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Doctor not found with id: 999");

        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void shouldThrowExceptionWhenPatientNotFound() {
        // Given
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(999L)).thenReturn(Optional.empty());
        appointmentRequest.setPatientId(999L);

        // When & Then
        assertThatThrownBy(() -> appointmentService.createNewAppointment(appointmentRequest))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Patient not found with id: 999");

        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void shouldReassignAppointmentToAnotherDoctorSuccessfully() {
        // Given
        Doctor newDoctor = Doctor.builder()
                .id(2L)
                .name("Dr. Johnson")
                .specialization("Neurology")
                .appointments(new ArrayList<>())
                .build();

        when(doctorRepository.findById(2L)).thenReturn(Optional.of(newDoctor));
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(appointment));

        // When
        Appointment result = appointmentService.reAssignAppointmentToAnotherDoctor(1L, 2L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getDoctor()).isEqualTo(newDoctor);
        verify(doctorRepository, times(1)).findById(2L);
        verify(appointmentRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenReassigningToNonExistentDoctor() {
        // Given
        when(doctorRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> appointmentService.reAssignAppointmentToAnotherDoctor(1L, 999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Doctor not found with id: 999");
    }
}


package com.itproject.HospitalManagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itproject.HospitalManagement.dto.AppointmentResponseDto;
import com.itproject.HospitalManagement.dto.CreateAppointmentRequestDto;
import com.itproject.HospitalManagement.dto.PatientResponseDto;
import com.itproject.HospitalManagement.service.AppointmentService;
import com.itproject.HospitalManagement.service.PatientService;
import com.itproject.HospitalManagement.type.BloodGroupTypeEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PatientService patientService;

    @MockitoBean
    private AppointmentService appointmentService;

    private PatientResponseDto patientResponse;
    private CreateAppointmentRequestDto appointmentRequest;
    private AppointmentResponseDto appointmentResponse;

    @BeforeEach
    void setUp() {
        patientResponse = new PatientResponseDto();
        patientResponse.setId(1L);
        patientResponse.setName("John Doe");
        patientResponse.setGender("Male");
        patientResponse.setBloodGroup(BloodGroupTypeEnum.A_POSITIVE);
        patientResponse.setBirthDate(LocalDate.of(1990, 1, 1));

        appointmentRequest = new CreateAppointmentRequestDto();
        appointmentRequest.setDoctorId(1L);
        appointmentRequest.setPatientId(1L);
        appointmentRequest.setAppointmentTime(LocalDateTime.now().plusDays(1));
        appointmentRequest.setReason("Regular checkup");

        appointmentResponse = new AppointmentResponseDto();
        appointmentResponse.setId(1L);
        appointmentResponse.setReason("Regular checkup");
    }

    @Test
    void shouldGetPatientProfileSuccessfully() throws Exception {
        // Given
        when(patientService.getPatientById(1L)).thenReturn(patientResponse);

        // When & Then
        mockMvc.perform(get("/patients/1/profile"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.bloodGroup").value("A_POSITIVE"));
    }

    @Test
    void shouldReturnNotFoundWhenPatientDoesNotExist() throws Exception {
        // Given
        when(patientService.getPatientById(999L)).thenReturn(null);

        // When & Then
        mockMvc.perform(get("/patients/999/profile"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateAppointmentSuccessfully() throws Exception {
        // Given
        when(appointmentService.createNewAppointment(any(CreateAppointmentRequestDto.class)))
                .thenReturn(appointmentResponse);

        // When & Then
        mockMvc.perform(post("/patients/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(appointmentRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.reason").value("Regular checkup"));
    }

    @Test
    void shouldFailToCreateAppointmentWithMissingDoctorId() throws Exception {
        // Given
        appointmentRequest.setDoctorId(null);

        // When & Then
        mockMvc.perform(post("/patients/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(appointmentRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldFailToCreateAppointmentWithPastDate() throws Exception {
        // Given
        appointmentRequest.setAppointmentTime(LocalDateTime.now().minusDays(1));

        // When & Then
        mockMvc.perform(post("/patients/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(appointmentRequest)))
                .andExpect(status().isBadRequest());
    }
}

package com.itproject.HospitalManagement.controller;

import com.itproject.HospitalManagement.dto.AppointmentResponseDto;
import com.itproject.HospitalManagement.service.DoctorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class DoctorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DoctorService doctorService;

    private List<AppointmentResponseDto> appointments;

    @BeforeEach
    void setUp() {
        AppointmentResponseDto appointment1 = new AppointmentResponseDto();
        appointment1.setId(1L);
        appointment1.setReason("Checkup");
        appointment1.setAppointmentTime(LocalDateTime.now().plusDays(1));

        AppointmentResponseDto appointment2 = new AppointmentResponseDto();
        appointment2.setId(2L);
        appointment2.setReason("Follow-up");
        appointment2.setAppointmentTime(LocalDateTime.now().plusDays(2));

        appointments = Arrays.asList(appointment1, appointment2);
    }

    @Test
    void shouldGetAllAppointmentsForDoctor() throws Exception {
        // Given
        Long doctorId = 1L;
        when(doctorService.getAllAppointmentsOfDoctor(doctorId)).thenReturn(appointments);

        // When & Then
        mockMvc.perform(get("/doctors/{doctorId}/appointments", doctorId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].reason").value("Checkup"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].reason").value("Follow-up"));
    }

    @Test
    void shouldReturnEmptyListWhenDoctorHasNoAppointments() throws Exception {
        // Given
        Long doctorId = 1L;
        when(doctorService.getAllAppointmentsOfDoctor(doctorId)).thenReturn(List.of());

        // When & Then
        mockMvc.perform(get("/doctors/{doctorId}/appointments", doctorId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
}

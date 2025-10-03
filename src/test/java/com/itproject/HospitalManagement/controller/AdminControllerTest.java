package com.itproject.HospitalManagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itproject.HospitalManagement.dto.DoctorResponseDto;
import com.itproject.HospitalManagement.dto.OnboardDoctorRequestDto;
import com.itproject.HospitalManagement.dto.PatientResponseDto;
import com.itproject.HospitalManagement.service.DoctorService;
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
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PatientService patientService;

    @MockitoBean
    private DoctorService doctorService;

    private List<PatientResponseDto> patients;
    private OnboardDoctorRequestDto onboardRequest;
    private DoctorResponseDto doctorResponse;

    @BeforeEach
    void setUp() {
        PatientResponseDto patient1 = new PatientResponseDto();
        patient1.setId(1L);
        patient1.setName("John Doe");
        patient1.setGender("Male");
        patient1.setBloodGroup(BloodGroupTypeEnum.A_POSITIVE);
        patient1.setBirthDate(LocalDate.of(1990, 1, 1));

        PatientResponseDto patient2 = new PatientResponseDto();
        patient2.setId(2L);
        patient2.setName("Jane Smith");
        patient2.setGender("Female");
        patient2.setBloodGroup(BloodGroupTypeEnum.O_POSITIVE);
        patient2.setBirthDate(LocalDate.of(1985, 5, 15));

        patients = Arrays.asList(patient1, patient2);

        onboardRequest = new OnboardDoctorRequestDto();
        onboardRequest.setUserId(1L);
        onboardRequest.setName("Dr. House");
        onboardRequest.setSpecialization("Cardiology");

        doctorResponse = new DoctorResponseDto();
        doctorResponse.setId(1L);
        doctorResponse.setName("Dr. House");
        doctorResponse.setSpecialization("Cardiology");
    }

    @Test
    void shouldGetAllPatientsWithDefaultPagination() throws Exception {
        // Given
        when(patientService.getAllPatients(0, 10)).thenReturn(patients);

        // When & Then
        mockMvc.perform(get("/admin/patients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("John Doe"))
                .andExpect(jsonPath("$[1].name").value("Jane Smith"));
    }

    @Test
    void shouldGetAllPatientsWithCustomPagination() throws Exception {
        // Given
        when(patientService.getAllPatients(1, 5)).thenReturn(patients);

        // When & Then
        mockMvc.perform(get("/admin/patients")
                        .param("page", "1")
                        .param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void shouldOnboardNewDoctorSuccessfully() throws Exception {
        // Given
        when(doctorService.onBoardNewDoctor(any(OnboardDoctorRequestDto.class)))
                .thenReturn(doctorResponse);

        // When & Then
        mockMvc.perform(post("/admin/onBoardNewDoctor")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(onboardRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Dr. House"))
                .andExpect(jsonPath("$.specialization").value("Cardiology"));
    }
}

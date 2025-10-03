package com.itproject.HospitalManagement.controller;


import com.itproject.HospitalManagement.dto.AppointmentResponseDto;
import com.itproject.HospitalManagement.dto.CreateAppointmentRequestDto;
import com.itproject.HospitalManagement.dto.PatientResponseDto;
import com.itproject.HospitalManagement.service.AppointmentService;
import com.itproject.HospitalManagement.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final AppointmentService appointmentService;

    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponseDto> createNewAppointment(@Valid @RequestBody CreateAppointmentRequestDto createAppointmentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createNewAppointment(createAppointmentRequestDto));
    }

    @GetMapping("/{patientId}/profile")
    public ResponseEntity<PatientResponseDto> getPatientProfile(@PathVariable Long patientId) {
        PatientResponseDto dto = patientService.getPatientById(patientId);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }
}

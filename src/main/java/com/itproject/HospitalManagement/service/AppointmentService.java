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
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public AppointmentResponseDto createNewAppointment(CreateAppointmentRequestDto createAppointmentRequestDto) {

        Long doctorId = createAppointmentRequestDto.getDoctorId();
        Long patientId = createAppointmentRequestDto.getPatientId();

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorId));
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));

        log.info("Creating appointment for patient {} with doctor {}", patientId, doctorId);

        Appointment appointment = Appointment.builder()
                        .appointmentTime(createAppointmentRequestDto.getAppointmentTime())
                                .reason(createAppointmentRequestDto.getReason())
                                        .build();

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        patient.getAppointments().add(appointment);
        doctor.getAppointments().add(appointment);

        appointment = appointmentRepository.save(appointment);
        return modelMapper.map(appointment, AppointmentResponseDto.class);
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long DoctorId) {
        Doctor doctor = doctorRepository.findById(DoctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + DoctorId));
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + appointmentId));

        appointment.setDoctor(doctor);
        doctor.getAppointments().add(appointment);

        return appointment;
    }
}

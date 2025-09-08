package com.itproject.HospitalManagement.service;

import com.itproject.HospitalManagement.entity.Appointment;
import com.itproject.HospitalManagement.entity.Doctor;
import com.itproject.HospitalManagement.entity.Patient;
import com.itproject.HospitalManagement.repository.AppointmentRepository;
import com.itproject.HospitalManagement.repository.DoctorRepository;
import com.itproject.HospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new RuntimeException("Doctor not found"));
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found"));

        if(appointment.getId() != null) {
            throw new IllegalArgumentException("New appointment cannot already have an ID");
        }

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        patient.getAppointments().add(appointment); // maintain bidirectional relationship
        doctor.getAppointments().add(appointment); // maintain bidirectional relationship

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long DoctorId) {
        Doctor doctor = doctorRepository.findById(DoctorId).orElseThrow(() -> new RuntimeException("Doctor not found"));
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setDoctor(doctor); //This will automatically call the update, because it's dirty in a transactional context

        doctor.getAppointments().add(appointment); // maintain bidirectional relationship

        return appointment; //No need as we are in a transactional context
    }
}

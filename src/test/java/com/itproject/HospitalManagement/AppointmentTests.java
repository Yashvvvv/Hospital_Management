package com.itproject.HospitalManagement;

import com.itproject.HospitalManagement.entity.Appointment;
import com.itproject.HospitalManagement.entity.Doctor;
import com.itproject.HospitalManagement.repository.AppointmentRepository;
import com.itproject.HospitalManagement.repository.DoctorRepository;
import com.itproject.HospitalManagement.service.AppointmentService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.time.LocalDate;

@SpringBootTest
public class AppointmentTests {

    @Autowired
    private AppointmentService appointmentService;
    private DoctorRepository doctorRepository;
    private AppointmentRepository appointmentRepository;

    @Test
    public void testCreateAppointment() {
//        Appointment appointment = Appointment.builder() //Used builder pattern to create an appointment object
//                .appointmentTime(LocalDate.of(2024, 7, 15).atTime(10, 30))
//                .reason("Regular Checkup")
//                .build();
//
//        var newAppointment = appointmentService.createNewAppointment(appointment, 1L, 1L); // Assuming doctorId=1 and patientId=1 exist in DB
//
//        System.out.println("Created Appointment: " + newAppointment);
//
//        var updatedAppointment = appointmentService.reAssignAppointmentToAnotherDoctor(newAppointment.getId(), 3L); // Reassign to doctorId=2
//
//        System.out.println("Reassigned Appointment to another Doctor: " + updatedAppointment);
    }
}

package com.itproject.HospitalManagement;

import com.itproject.HospitalManagement.entity.Patient;
import com.itproject.HospitalManagement.repository.PatientRepository;
import com.itproject.HospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository() {
        // This is a placeholder for actual tests.
        // In a real-world scenario, you would use Spring's testing framework
        // to test the PatientRepository methods.
        List<Patient> patientList = patientRepository.findAll();
        System.out.println("Number of patients: " + patientList.size());
    }

    @Test
    public void testTransactionalMethods(){
        Patient patient = patientService.getPatientById(1L);
        System.out.println("Patient: " + patient);
    }
}

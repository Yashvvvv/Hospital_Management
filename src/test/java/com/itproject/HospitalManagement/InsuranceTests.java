package com.itproject.HospitalManagement;

import com.itproject.HospitalManagement.entity.Insurance;
import com.itproject.HospitalManagement.entity.Patient;
import com.itproject.HospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.UUID;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Test
    @Transactional
    public void testInsurance(){

        Insurance insurance = Insurance.builder()
                .policyNumber("INS" + UUID.randomUUID().toString().substring(0, 8))
                .provider("HealthSecure")
                .validUntil(LocalDate.of(2025, 12, 31))
                .build();
        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println("Assigned Insurance to Patient ID: " + patient.getId() + ", Name: " + patient.getName());

        Patient updatedPatient = insuranceService.disassociateInsuranceFromPatient(1L);
        System.out.println("Disassociated Insurance from Patient ID: " + updatedPatient.getId() + ", Name: " + updatedPatient.getName());
    }
}

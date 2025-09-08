package com.itproject.HospitalManagement;

import com.itproject.HospitalManagement.entity.Insurance;
import com.itproject.HospitalManagement.entity.Patient;
import com.itproject.HospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Test
    public void testInsurance(){

        Insurance insurance = Insurance.builder()
                .policyNumber("INS123456")
                .provider("HealthSecure")
                .validUntil(LocalDate.of(2025, 12, 31))
                .build();
        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println("Assigned Insurance to Patient: " + patient);

        Patient updatedPatient = insuranceService.disassociateInsuranceFromPatient(1L);
        System.out.println("Disassociated Insurance from Patient: " + updatedPatient);
    }
}

package com.itproject.HospitalManagement;

import com.itproject.HospitalManagement.dto.BloodGroupCountResponseEntity;
import com.itproject.HospitalManagement.entity.Patient;
import com.itproject.HospitalManagement.repository.PatientRepository;
import com.itproject.HospitalManagement.service.PatientService;
import com.itproject.HospitalManagement.type.BloodGroupTypeEnum;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository() {
        List<Patient> patientList = patientRepository.findAllPatientWithAppointments();
        System.out.println("Number of patients: " + patientList.size());
    }

    @Test
    public void testTransactionalMethods(){
//        Patient patient = patientService.getPatientById(1L);
//        Patient patient1 = patientRepository.findByName("Maya Iyer");

//        List<Patient> patientList = patientRepository.findByDateOfBirthOrEmail(LocalDate.of(1991, 05, 05 ), "siddharth.nair9@example.com");

//        List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupTypeEnum.A_POSITIVE);

//        List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1995, 01, 01));

//        List<Patient> patientList = patientRepository.findAllPatients();


        Page<Patient> patientList = patientRepository.findAllPatients(PageRequest.of(0, 5, Sort.by("name")));
        for(Patient patient : patientList){
            System.out.println("Patient ID: " + patient.getId() + ", Name: " + patient.getName());
        }


//        int rowsUpdated = patientRepository.updateNameWithId( "Aarav Sharma", 1L);
//        System.out.println(rowsUpdated);

//        List<BloodGroupCountResponseEntity> bloodGroupCounts = patientRepository.countEachByBloodGroupType();
//        for(BloodGroupCountResponseEntity bloodGroupCountResponseEntity : bloodGroupCounts){
//            System.out.println(bloodGroupCountResponseEntity);
//        }
    }
}

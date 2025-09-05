package com.itproject.HospitalManagement.service;

import com.itproject.HospitalManagement.entity.Patient;
import com.itproject.HospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    @Autowired
    private final PatientRepository patientRepository;

    @Transactional
    public Patient getPatientById(Long id) {
        Patient p1 = patientRepository.findById(id).orElse(null);

        Patient p2 = patientRepository.findById(id).orElse(null);


        System.out.println(p1 == p2);
        return p1;
    }
}

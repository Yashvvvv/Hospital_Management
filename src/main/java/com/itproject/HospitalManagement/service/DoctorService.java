package com.itproject.HospitalManagement.service;

import com.itproject.HospitalManagement.dto.AppointmentResponseDto;
import com.itproject.HospitalManagement.dto.DoctorResponseDto;
import com.itproject.HospitalManagement.dto.OnboardDoctorRequestDto;
import com.itproject.HospitalManagement.entity.Doctor;
import com.itproject.HospitalManagement.error.ResourceAlreadyExistsException;
import com.itproject.HospitalManagement.error.ResourceNotFoundException;
import com.itproject.HospitalManagement.repository.DoctorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    public List<DoctorResponseDto> getAllDoctors() {
        log.info("Fetching all doctors");
        return doctorRepository.findAll()
                .stream()
                .map(doctor -> modelMapper.map(doctor, DoctorResponseDto.class))
                .collect(Collectors.toList());
    }

    public List<AppointmentResponseDto> getAllAppointmentsOfDoctor(Long doctorId) {
        log.info("Fetching appointments for doctor with id: {}", doctorId);
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorId));

        return doctor.getAppointments()
                .stream()
                .map(appointment -> modelMapper.map(appointment, AppointmentResponseDto.class))
                .collect(Collectors.toList());
    }

    @Transactional
    public DoctorResponseDto onBoardNewDoctor(OnboardDoctorRequestDto onBoardDoctorRequestDto) {
        if(doctorRepository.existsById(onBoardDoctorRequestDto.getUserId())) {
            throw new ResourceAlreadyExistsException("Doctor already exists with id: " + onBoardDoctorRequestDto.getUserId());
        }

        log.info("Onboarding new doctor: {}", onBoardDoctorRequestDto.getName());

        Doctor doctor = Doctor.builder()
                .name(onBoardDoctorRequestDto.getName())
                .specialization(onBoardDoctorRequestDto.getSpecialization())
                .build();


        return modelMapper.map(doctorRepository.save(doctor), DoctorResponseDto.class);
    }
}
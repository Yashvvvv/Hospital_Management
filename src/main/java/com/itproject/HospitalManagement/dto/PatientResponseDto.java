package com.itproject.HospitalManagement.dto;

import com.itproject.HospitalManagement.type.BloodGroupTypeEnum;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientResponseDto {
    private Long id;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private BloodGroupTypeEnum bloodGroup;
}

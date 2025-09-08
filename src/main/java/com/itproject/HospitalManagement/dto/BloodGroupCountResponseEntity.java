package com.itproject.HospitalManagement.dto;

import com.itproject.HospitalManagement.type.BloodGroupTypeEnum;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupCountResponseEntity {

    private BloodGroupTypeEnum bloodGroup;
    private Long count;
}

package com.itproject.HospitalManagement.dto;

import com.itproject.HospitalManagement.type.BloodGroupTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupCountResponseEntity {

    private BloodGroupTypeEnum bloodGroupType;
    private Long count;
}

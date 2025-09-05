package com.itproject.HospitalManagement.entity;

import com.itproject.HospitalManagement.type.BloodGroupTypeEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDate;

@Entity
@ToString
@Getter
@Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@ToString.Exclude
    private String name;

    private String Email;

    private LocalDate dateOfBirth;

    private String gender;

    @Enumerated(EnumType.STRING)
    private BloodGroupTypeEnum bloodGroup;


}
